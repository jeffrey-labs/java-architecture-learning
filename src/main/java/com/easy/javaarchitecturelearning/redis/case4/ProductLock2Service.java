package com.easy.javaarchitecturelearning.redis.case4;

//public class ProductLock2Service {
//}

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
//import javax.annotation.Resource;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class ProductLock2Service {

    @Resource
    private RedisCacheCommonUtil redisCacheCommonUtil;

    // 热点商品缓存过期时间：30分钟（模拟缓存过期场景）
    private static final long CACHE_EXPIRE_TIME = 30;
    // 分布式锁过期时间：5秒（足够数据库查询+更新缓存）
    private static final long LOCK_EXPIRE_TIME = 5;
    // 重试等待时间：100毫秒（避免频繁重试）
    private static final long RETRY_WAIT_TIME = 100;

    /**
     * 查询商品（互斥锁解决缓存击穿）
     */
    public String getHotProductById(Long productId) {
        String cacheKey = "hot_product:" + productId;
        String lockKey = "lock:hot_product:" + productId;

        // 1. 先查缓存
        Object cacheValue = redisCacheCommonUtil.getCache(cacheKey);
        if (cacheValue != null) {
            log.info("缓存命中，productId={}", productId);
            return (String) cacheValue;
        }

        // 2. 缓存未命中，尝试获取分布式锁
        String requestId = UUID.randomUUID().toString(); // 请求唯一标识
        boolean lockSuccess = false;
        try {
            lockSuccess = redisCacheCommonUtil.tryLock(lockKey, requestId, LOCK_EXPIRE_TIME);
            if (lockSuccess) {
                // 3. 获取锁成功：查询数据库并更新缓存
                log.info("获取锁成功，开始查询数据库，productId={}", productId);
                String productInfo = queryProductFromDB(productId);
                // 更新缓存（设置过期时间）
                redisCacheCommonUtil.setCache(cacheKey, productInfo, CACHE_EXPIRE_TIME, TimeUnit.MINUTES);
                log.info("数据库查询完成，更新缓存，productId={}", productId);
                return productInfo;
            } else {
                // 4. 获取锁失败：等待后重试（最多重试5次）
                log.info("获取锁失败，等待重试，productId={}", productId);
                int retryCount = 0;
                while (retryCount < 5) {
                    Thread.sleep(RETRY_WAIT_TIME);
                    cacheValue = redisCacheCommonUtil.getCache(cacheKey);
                    if (cacheValue != null) {
                        log.info("重试后缓存命中，productId={}", productId);
                        return (String) cacheValue;
                    }
                    retryCount++;
                }
                // 重试5次仍未命中，返回兜底数据（避免返回null）
                log.warn("重试多次未命中缓存，返回兜底数据，productId={}", productId);
                return "商品暂未加载，请稍后重试";
            }
        } catch (InterruptedException e) {
            log.error("获取锁/重试过程中断", e);
            Thread.currentThread().interrupt();
            return "系统繁忙，请稍后重试";
        } finally {
            // 5. 释放锁（只有获取锁成功的请求才释放）
            if (lockSuccess) {
                redisCacheCommonUtil.releaseLock(lockKey, requestId);
                log.info("释放锁成功，productId={}", productId);
            }
        }
    }

    /**
     * 模拟数据库查询（热点商品：ID=1001）
     */
    private String queryProductFromDB(Long productId) {
        // 模拟数据库查询耗时（50毫秒）
        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        if (1001L == productId ) {
            return "小米14 Pro（秒杀款） | 4999元 | 库存1000";
        }
        return "商品不存在";
    }
}
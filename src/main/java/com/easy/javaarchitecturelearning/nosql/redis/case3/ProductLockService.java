package com.easy.javaarchitecturelearning.nosql.redis.case3;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
//import javax.annotation.Resource;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class ProductLockService {

    @Resource
    private RedisCacheUtilPlus redisCacheUtilPlus;

    // Hot product cache expiration time: 30 minutes (simulating cache expiration)
    private static final long CACHE_EXPIRE_TIME = 30;
    // Distributed lock expiration time: 5 seconds (enough for DB query + cache update)
    private static final long LOCK_EXPIRE_TIME = 5;
    // Retry wait interval: 100 ms (to avoid frequent retries)
    private static final long RETRY_WAIT_TIME = 100;

    /**
     * Queries a product using a mutex lock to prevent cache breakdown.
     */
    public String getHotProductById(Long productId) {
        String cacheKey = "hot_product:" + productId;
        String lockKey = "lock:hot_product:" + productId;

        // 1. Check cache first
        Object cacheValue = redisCacheUtilPlus.getCache(cacheKey);
        if (cacheValue != null) {
            log.info("缓存命中，productId={}", productId);
            return (String) cacheValue;
        }

        // 2. Cache miss; try to acquire distributed lock
        String requestId = UUID.randomUUID().toString(); // Unique request identifier
        boolean lockSuccess = false;
        try {
            lockSuccess = redisCacheUtilPlus.tryLock(lockKey, requestId, LOCK_EXPIRE_TIME);
            if (lockSuccess) {
                // 3. Lock acquired: query database and update cache
                log.info("获取锁成功，开始查询数据库，productId={}", productId);
                String productInfo = queryProductFromDB(productId);
                // Update cache with expiration time
                redisCacheUtilPlus.setCache(cacheKey, productInfo, CACHE_EXPIRE_TIME, TimeUnit.MINUTES);
                log.info("数据库查询完成，更新缓存，productId={}", productId);
                return productInfo;
            } else {
                // 4. Failed to acquire lock: wait and retry (up to 5 times)
                log.info("获取锁失败，等待重试，productId={}", productId);
                int retryCount = 0;
                while (retryCount < 5) {
                    Thread.sleep(RETRY_WAIT_TIME);
                    cacheValue = redisCacheUtilPlus.getCache(cacheKey);
                    if (cacheValue != null) {
                        log.info("重试后缓存命中，productId={}", productId);
                        return (String) cacheValue;
                    }
                    retryCount++;
                }
                // Still a cache miss after 5 retries; return fallback data instead of null
                log.warn("重试多次未命中缓存，返回兜底数据，productId={}", productId);
                return "商品暂未加载，请稍后重试";
            }
        } catch (InterruptedException e) {
            log.error("获取锁/重试过程中断", e);
            Thread.currentThread().interrupt();
            return "系统繁忙，请稍后重试";
        } finally {
            // 5. Release lock (only if this request acquired it)
            if (lockSuccess) {
                redisCacheUtilPlus.releaseLock(lockKey, requestId);
                log.info("释放锁成功，productId={}", productId);
            }
        }
    }

    /**
     * Simulates a database query (hot product: ID=1001).
     */
    private String queryProductFromDB(Long productId) {
        // Simulate database query latency (50 ms)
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
package com.easy.javaarchitecturelearning.redis.case5;

import com.easy.javaarchitecturelearning.redis.case1.RedisCacheUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.Random;
/***
 *
 * Java实现 缓存雪崩（过期时间随机 + 集群部署 + 熔断）
 *
 * */
@Slf4j
@Service
public class Product5Service {

    @Resource
    private RedisCacheUtil5 redisCacheUtil5;

    // 基础过期时间：30分钟（1800秒）
    private static final long BASE_EXPIRE_TIME = 30 * 60;

    /**
     * 查询商品（带随机过期时间）
     */
    public String getProductById(Long productId) {
        String cacheKey = "product:" + productId;

        // 1. 查缓存
        Object cacheValue = redisCacheUtil5.getCache(cacheKey);
        if (cacheValue != null) {
            log.info("缓存命中，productId={}", productId);
            return (String) cacheValue;
        }

        // 2. 缓存未命中，查数据库
        log.info("缓存未命中，查询数据库，productId={}", productId);
        String productInfo = queryProductFromDB(productId);

        // 3. 存入缓存（带随机过期时间）
        if (productInfo != null) {
            redisCacheUtil5.setCacheWithRandomExpire(cacheKey, productInfo, BASE_EXPIRE_TIME);
        }

        return productInfo;
    }

    /**
     * 模拟数据库查询
     */
    private String queryProductFromDB(Long productId) {
        // 模拟耗时
        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        // 模拟商品数据（ID 1001~1100为有效商品）
        if (productId >= 1001 && productId <= 1100) {
            return "商品" + productId + " | 测试数据 | 价格：" + (100 + RANDOM.nextInt(900)) + "元";
        }
        return null;
    }

    private static final Random RANDOM = new Random();
}
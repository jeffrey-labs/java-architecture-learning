package com.easy.javaarchitecturelearning.nosql.redis.case5;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.Random;
/***
 *
 * Java implementation for cache avalanche prevention (randomized expiration + cluster deployment + circuit breaking)
 *
 * */
@Slf4j
@Service
public class Product5Service {

    @Resource
    private RedisCacheUtil5 redisCacheUtil5;

    // Base expiration time: 30 minutes (1800 seconds)
    private static final long BASE_EXPIRE_TIME = 30 * 60;

    /**
     * Queries a product (with randomized cache expiration).
     */
    public String getProductById(Long productId) {
        String cacheKey = "product:" + productId;

        // 1. Check cache
        Object cacheValue = redisCacheUtil5.getCache(cacheKey);
        if (cacheValue != null) {
            log.info("缓存命中，productId={}", productId);
            return (String) cacheValue;
        }

        // 2. Cache miss; query database
        log.info("缓存未命中，查询数据库，productId={}", productId);
        String productInfo = queryProductFromDB(productId);

        // 3. Store in cache with randomized expiration time
        if (productInfo != null) {
            redisCacheUtil5.setCacheWithRandomExpire(cacheKey, productInfo, BASE_EXPIRE_TIME);
        }

        return productInfo;
    }

    /**
     * Simulates a database query.
     */
    private String queryProductFromDB(Long productId) {
        // Simulate latency
        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        // Mock product data (IDs 1001~1100 are valid products)
        if (productId >= 1001 && productId <= 1100) {
            return "商品" + productId + " | 测试数据 | 价格：" + (100 + RANDOM.nextInt(900)) + "元";
        }
        return null;
    }

    private static final Random RANDOM = new Random();
}
package com.easy.javaarchitecturelearning.nosql.redis.case1;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class ProductService {

    @Resource
    private RedisCacheUtil redisCacheUtil;

    // Expiration time for null-value cache: 5 minutes (short, to avoid caching too many invalid null entries)
    private static final long NULL_VALUE_EXPIRE_TIME = 5;

    /**
     * Queries a product with null-value caching.
     */
    public String getProductById(Long productId) {
        // 1. Define cache key
        String cacheKey = "product:" + productId;

        // 2. Check cache first
        Object cacheValue = redisCacheUtil.getCache(cacheKey);
        if (cacheValue != null) {
            // 2.1 Cache hit: if it is a null placeholder, return null directly
            if ("".equals(cacheValue)) {
                log.info("缓存命中空值，productId={}", productId);
                return null;
            }
            // 2.2 Cache hit with valid data; return it
            log.info("缓存命中有效数据，productId={}", productId);
            return (String) cacheValue;
        }

        // 3. Cache miss; query the database (simulated DB query)
        log.info("缓存未命中，查询数据库，productId={}", productId);
        String productInfo = queryProductFromDB(productId);

        // 4. Handle database query result
        if (productInfo == null) {
            // 4.1 No data in DB: store empty value in cache to prevent cache penetration
            redisCacheUtil.setCache(cacheKey, "", NULL_VALUE_EXPIRE_TIME, TimeUnit.MINUTES);
            log.info("数据库无数据，存入空值缓存，productId={}", productId);
            return null;
        }

        // 4.2 Data found in DB: store in cache with a longer expiration time (e.g., 1 hour)
        redisCacheUtil.setCache(cacheKey, productInfo, 60, TimeUnit.MINUTES);
        log.info("数据库有数据，存入缓存，productId={}", productId);
        return productInfo;
    }

    /**
     * Simulates a database query.
     */
    private String queryProductFromDB(Long productId) {
        // Mock logic: only product with ID 1001 exists
        if (1001L == productId ) {
            return "小米14 Pro | 4999元 | 库存1000";
        }
        // All other IDs do not exist
        return null;
    }
}
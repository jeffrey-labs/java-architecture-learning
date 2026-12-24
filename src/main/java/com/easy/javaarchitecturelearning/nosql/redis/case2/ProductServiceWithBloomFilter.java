package com.easy.javaarchitecturelearning.nosql.redis.case2;

import com.easy.javaarchitecturelearning.nosql.redis.case1.RedisCacheUtil;
import com.google.common.hash.BloomFilter;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
//import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class ProductServiceWithBloomFilter {

    @Resource
    private RedisCacheUtil redisCacheUtil;
    @Resource
    private BloomFilter<Long> productIdBloomFilter;

    private static final long NULL_VALUE_EXPIRE_TIME = 5;

    /**
     * Queries a product using a Bloom filter and null-value caching.
     */
    public String getProductById(Long productId) {
        // 1. Pre-check with Bloom filter: determine whether the ID might exist
        if (!productIdBloomFilter.mightContain(productId)) {
            log.info("布隆过滤器拦截：ID不存在，productId={}", productId);
            return null;
        }

        // 2. Bloom filter passed; proceed with null-value caching flow (same as Solution 1)
        String cacheKey = "product:" + productId;
        Object cacheValue = redisCacheUtil.getCache(cacheKey);
        if (cacheValue != null) {
            if ("".equals(cacheValue)) {
                log.info("缓存命中空值，productId={}", productId);
                return null;
            }
            log.info("缓存命中有效数据，productId={}", productId);
            return (String) cacheValue;
        }

        // 3. Query database
        log.info("缓存未命中，查询数据库，productId={}", productId);
        String productInfo = queryProductFromDB(productId);

        // 4. Handle result (null-value caching)
        if (productInfo == null) {
            redisCacheUtil.setCache(cacheKey, "", NULL_VALUE_EXPIRE_TIME, TimeUnit.MINUTES);
            log.info("数据库无数据，存入空值缓存，productId={}", productId);
            return null;
        }

        redisCacheUtil.setCache(cacheKey, productInfo, 60, TimeUnit.MINUTES);
        log.info("数据库有数据，存入缓存，productId={}", productId);
        return productInfo;
    }

    /**
     * Simulates a database query.
     */
    private String queryProductFromDB(Long productId) {
        if (productId >= 1001 && productId <= 1100) {
            return "商品" + productId + " | 测试数据";
        }
        return null;
    }
}
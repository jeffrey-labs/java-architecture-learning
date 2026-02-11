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
     * 查询商品（布隆过滤器 + 空值缓存）
     */
    public String getProductById(Long productId) {
        // 1. 布隆过滤器前置拦截：判断ID是否可能存在
        if (!productIdBloomFilter.mightContain(productId)) {
            log.info("布隆过滤器拦截：ID不存在，productId={}", productId);
            return null;
        }

        // 2. 布隆过滤器通过，走空值缓存流程（同方案1）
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

        // 3. 查数据库
        log.info("缓存未命中，查询数据库，productId={}", productId);
        String productInfo = queryProductFromDB(productId);

        // 4. 处理结果（空值缓存）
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
     * 模拟数据库查询
     */
    private String queryProductFromDB(Long productId) {
        if (productId >= 1001 && productId <= 1100) {
            return "商品" + productId + " | 测试数据";
        }
        return null;
    }
}
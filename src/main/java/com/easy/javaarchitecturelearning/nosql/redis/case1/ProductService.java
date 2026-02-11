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

    // 空值缓存过期时间：5分钟（较短，避免缓存大量无效空值）
    private static final long NULL_VALUE_EXPIRE_TIME = 5;

    /**
     * 查询商品（带空值缓存）
     */
    public String getProductById(Long productId) {
        // 1. 定义缓存Key
        String cacheKey = "product:" + productId;

        // 2. 先查缓存
        Object cacheValue = redisCacheUtil.getCache(cacheKey);
        if (cacheValue != null) {
            // 2.1 缓存命中：如果是空值，直接返回null
            if ("".equals(cacheValue)) {
                log.info("缓存命中空值，productId={}", productId);
                return null;
            }
            // 2.2 缓存命中有效数据，返回
            log.info("缓存命中有效数据，productId={}", productId);
            return (String) cacheValue;
        }

        // 3. 缓存未命中，查数据库（模拟DB查询）
        log.info("缓存未命中，查询数据库，productId={}", productId);
        String productInfo = queryProductFromDB(productId);

        // 4. 处理数据库查询结果
        if (productInfo == null) {
            // 4.1 数据库无数据：存入空值缓存，防止穿透
            redisCacheUtil.setCache(cacheKey, "", NULL_VALUE_EXPIRE_TIME, TimeUnit.MINUTES);
            log.info("数据库无数据，存入空值缓存，productId={}", productId);
            return null;
        }

        // 4.2 数据库有数据：存入缓存（设置较长过期时间，比如1小时）
        redisCacheUtil.setCache(cacheKey, productInfo, 60, TimeUnit.MINUTES);
        log.info("数据库有数据，存入缓存，productId={}", productId);
        return productInfo;
    }

    /**
     * 模拟数据库查询
     */
    private String queryProductFromDB(Long productId) {
        // 模拟逻辑：仅ID为1001的商品存在
        if (1001L == productId ) {
            return "小米14 Pro | 4999元 | 库存1000";
        }
        // 其他ID均不存在
        return null;
    }
}
package com.easy.javaarchitecturelearning.redis;

import com.easy.javaarchitecturelearning.nosql.redis.case1.ProductService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;


/****
 * Redis: Cache penetration (null-value caching + Bloom filter)
 *
 *
 * */

@SpringBootTest
public class ProductServiceTest {

    @Resource
    private ProductService productService;

    @Test
    public void testCachePenetration() {
        // First query for non-existent product (ID=9999): hits DB and caches null value
        System.out.println("第一次查询ID=9999：" + productService.getProductById(9999L));
        // Second query for ID=9999: hits null-value cache without querying DB
        System.out.println("第二次查询ID=9999：" + productService.getProductById(9999L));
        // Query existing product (ID=1001): hits DB and caches valid value
        System.out.println("查询ID=1001：" + productService.getProductById(1001L));
    }
}
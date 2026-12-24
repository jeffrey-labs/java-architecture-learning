package com.easy.javaarchitecturelearning.redis;

import com.easy.javaarchitecturelearning.nosql.redis.case2.ProductServiceWithBloomFilter;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
//import javax.annotation.Resource;

/***
 *
 * Redis: Cache penetration (null-value caching + Bloom filter)
 *
 * Solution 2: Bloom filter (advanced approach)
 *
 * Core Idea
 * A Bloom filter is a space-efficient probabilistic data structure that quickly checks whether an element exists (may have false positives, never false negatives).
 * Preload all valid product IDs into the Bloom filter so requests pass through it first:
 * If ID is not present -> return immediately without querying cache or database;
 * If ID may be present -> proceed with the cache + database lookup flow.
 *
 *
 * */
@SpringBootTest
public class ProductServiceWithBloomFilterTest {

    @Resource
    private ProductServiceWithBloomFilter productServiceWithBloomFilter;

    @Test
    public void testBloomFilter() {
        // ID=9999: intercepted directly by Bloom filter without querying cache or DB
        System.out.println("查询ID=9999：" + productServiceWithBloomFilter.getProductById(9999L));
        // ID=1001: passes Bloom filter, checks cache -> queries DB -> writes to cache
        System.out.println("第一次查询ID=1001：" + productServiceWithBloomFilter.getProductById(1001L));
        // ID=1001: second query hits cache
        System.out.println("第二次查询ID=1001：" + productServiceWithBloomFilter.getProductById(1001L));
    }
}
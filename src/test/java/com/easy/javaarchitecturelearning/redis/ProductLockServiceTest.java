package com.easy.javaarchitecturelearning.redis;

import com.easy.javaarchitecturelearning.nosql.redis.case3.ProductLockService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
//import javax.annotation.Resource;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/****
 *
 * Redis: Java implementation of cache breakdown prevention (mutex lock + never-expiring hot data)
 *
 * Core Idea
 * When a cache entry expires, only one request can acquire the distributed lock to query the database and rebuild the cache;
 * other requests that fail to acquire the lock wait briefly and retry until the cache is updated.
 * This ensures only one request hits the database at a time, preventing cache breakdown.
 *
 * */
@SpringBootTest
public class ProductLockServiceTest {

    @Resource
    private ProductLockService productLockService;

    // Simulate 100 concurrent requests
    private static final int CONCURRENT_COUNT = 100;

    @Test
    public void testCacheBreakdown() throws InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(20);
        CountDownLatch countDownLatch = new CountDownLatch(CONCURRENT_COUNT);

        // Delete cache first to simulate cache expiration
        // redisCacheUtil.delete("hot_product:1001");

        for (int i = 0; i < CONCURRENT_COUNT; i++) {
            executorService.submit(() -> {
                try {
                    String result = productLockService.getHotProductById(1001L);
                    System.out.println("请求结果：" + result);
                } finally {
                    countDownLatch.countDown();
                }
            });
        }

        countDownLatch.await();
        executorService.shutdown();
        System.out.println("所有请求执行完成");
    }
}
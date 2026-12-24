package com.easy.javaarchitecturelearning.redis;

import com.easy.javaarchitecturelearning.nosql.redis.case4.ProductLock2Service;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/***
 * Redis cache breakdown solutions:
 * Solution 2: Never-expiring hot data - advanced approach
 *
 * Core Idea
 * Do not set an expiration time on hot keys to avoid breakdown caused by cache expiry; keep data fresh via two mechanisms:
 * Background async threads periodically refresh the cache (e.g., once per minute);
 * Proactively update the cache when data changes (e.g., update immediately when product inventory changes).
 *
 *
 *
 * */
@SpringBootTest
public class ProductLockServiceTest2 {

    @Resource
    private ProductLock2Service productLock2Service;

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
                    String result = productLock2Service.getHotProductById(1001L);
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

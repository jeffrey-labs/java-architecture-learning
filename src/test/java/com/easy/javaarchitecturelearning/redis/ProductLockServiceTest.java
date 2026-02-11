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
 * Redis: Java实现缓存击穿（互斥锁 + 热点数据永不过期)
 *
 * 核心思路
 * 当缓存失效时，只有一个请求能获取分布式锁，去数据库查询并更新缓存；其他请求获取不到锁，则等待一段时间后重试，
 * 直到缓存更新完成。这样能保证同一时间只有一个请求访问数据库，避免击穿。
 *
 * */
@SpringBootTest
public class ProductLockServiceTest {

    @Resource
    private ProductLockService productLockService;

    // 模拟100个并发请求
    private static final int CONCURRENT_COUNT = 100;

    @Test
    public void testCacheBreakdown() throws InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(20);
        CountDownLatch countDownLatch = new CountDownLatch(CONCURRENT_COUNT);

        // 先删除缓存，模拟缓存过期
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
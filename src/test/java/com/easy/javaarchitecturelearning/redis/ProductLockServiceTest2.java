package com.easy.javaarchitecturelearning.redis;

//public class ProductLockServiceTest2 {
//}

import com.easy.javaarchitecturelearning.redis.case3.ProductLockService;
import com.easy.javaarchitecturelearning.redis.case4.ProductLock2Service;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
//import javax.annotation.Resource;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/***
 * Redis 缓存击穿方案：
 * 方案 2：热点数据永不过期 - 进阶方案
 *
 * 核心思路
 * 对热点 Key不设置缓存过期时间，避免缓存过期导致的击穿；同时通过两种方式保证缓存数据新鲜：
 * 后台异步线程定期更新缓存（比如每分钟更新一次）；
 * 数据变更时主动更新缓存（比如商品库存变化时，立即更新缓存）。
 *
 *
 *
 * */
@SpringBootTest
public class ProductLockServiceTest2 {

    @Resource
    private ProductLock2Service productLock2Service;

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

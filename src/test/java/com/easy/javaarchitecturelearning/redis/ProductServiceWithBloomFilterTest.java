package com.easy.javaarchitecturelearning.redis;

import com.easy.javaarchitecturelearning.nosql.redis.case2.ProductServiceWithBloomFilter;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
//import javax.annotation.Resource;

/***
 *
 * Redis: 缓存穿透（空值缓存 + 布隆过滤器)
 *
 * 方案 2：布隆过滤器（进阶方案）
 *
 * 核心思路
 * 布隆过滤器是一种空间高效的概率型数据结构，能快速判断一个元素是否存在（存在一定误判率，但不会漏判）。提前将所有有效商品 ID加载到布隆过滤器，请求先经过过滤器：
 * 若判断 ID 不存在 → 直接返回，不查缓存 / 数据库；
 * 若判断 ID 存在 → 再走缓存 + 数据库流程。
 *
 *
 * */
@SpringBootTest
public class ProductServiceWithBloomFilterTest {

    @Resource
    private ProductServiceWithBloomFilter productServiceWithBloomFilter;

    @Test
    public void testBloomFilter() {
        // ID=9999：布隆过滤器直接拦截，不查缓存/数据库
        System.out.println("查询ID=9999：" + productServiceWithBloomFilter.getProductById(9999L));
        // ID=1001：布隆过滤器通过，查缓存→数据库→存入缓存
        System.out.println("第一次查询ID=1001：" + productServiceWithBloomFilter.getProductById(1001L));
        // ID=1001：第二次查询命中缓存
        System.out.println("第二次查询ID=1001：" + productServiceWithBloomFilter.getProductById(1001L));
    }
}
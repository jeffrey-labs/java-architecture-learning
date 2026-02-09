package com.easy.javaarchitecturelearning.redis;

import com.easy.javaarchitecturelearning.redis.case1.ProductService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
//import javax.annotation.Resource;

/****
 * Redis: 缓存穿透（空值缓存 + 布隆过滤器)
 *
 *
 * */

@SpringBootTest
public class ProductServiceTest {

    @Resource
    private ProductService productService;

    @Test
    public void testCachePenetration() {
        // 第一次查询不存在的商品（ID=9999）：查数据库，存入空值缓存
        System.out.println("第一次查询ID=9999：" + productService.getProductById(9999L));
        // 第二次查询ID=9999：命中空值缓存，不查数据库
        System.out.println("第二次查询ID=9999：" + productService.getProductById(9999L));
        // 查询存在的商品（ID=1001）：查数据库，存入有效缓存
        System.out.println("查询ID=1001：" + productService.getProductById(1001L));
    }
}
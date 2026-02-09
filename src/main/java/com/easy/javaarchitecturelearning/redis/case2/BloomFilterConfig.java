package com.easy.javaarchitecturelearning.redis.case2;

import com.google.common.hash.BloomFilter;
import com.google.common.hash.Funnels;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Configuration
public class BloomFilterConfig {

    // 预计存入的元素数量（比如系统中有10万件商品）
    private static final long EXPECTED_INSERTIONS = 100000;
    // 误判率（越小越精准，但占用空间越大）：0.01=1%
    private static final double FPP = 0.01;

    /**
     * 初始化商品ID布隆过滤器
     */
    @Bean
    public BloomFilter<Long> productIdBloomFilter() {
        // 1. 创建布隆过滤器
        BloomFilter<Long> bloomFilter = BloomFilter.create(
                Funnels.longFunnel(),  // 数据类型：Long（商品ID）
                EXPECTED_INSERTIONS,   // 预计元素数
                FPP                    // 误判率
        );

        // 2. 模拟加载所有有效商品ID（实际项目中从数据库批量加载）
        List<Long> validProductIds = getValidProductIdsFromDB();
        for (Long id : validProductIds) {
            bloomFilter.put(id);
        }

        return bloomFilter;
    }

    /**
     * 模拟从数据库获取所有有效商品ID
     */
    private List<Long> getValidProductIdsFromDB() {
        List<Long> ids = new ArrayList<>();
        // 模拟：有效ID为1001-1100
        for (long i = 1001; i <= 1100; i++) {
            ids.add(i);
        }
        return ids;
    }
}
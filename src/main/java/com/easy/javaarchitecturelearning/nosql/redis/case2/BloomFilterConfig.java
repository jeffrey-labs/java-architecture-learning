package com.easy.javaarchitecturelearning.nosql.redis.case2;

import com.google.common.hash.BloomFilter;
import com.google.common.hash.Funnels;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.ArrayList;
import java.util.List;

@Configuration
public class BloomFilterConfig {

    // Expected number of insertions (e.g., 100,000 products in the system)
    private static final long EXPECTED_INSERTIONS = 100000;
    // False positive probability (smaller is more accurate, but uses more memory): 0.01 = 1%
    private static final double FPP = 0.01;

    /**
     * Initializes the product ID Bloom filter.
     */
    @Bean
    public BloomFilter<Long> productIdBloomFilter() {
        // 1. Create the Bloom filter
        BloomFilter<Long> bloomFilter = BloomFilter.create(
                Funnels.longFunnel(),  // Data type: Long (product ID)
                EXPECTED_INSERTIONS,   // Expected insertions
                FPP                    // False positive probability
        );

        // 2. Simulate loading all valid product IDs (in production, batch-load from DB)
        List<Long> validProductIds = getValidProductIdsFromDB();
        for (Long id : validProductIds) {
            bloomFilter.put(id);
        }

        return bloomFilter;
    }

    /**
     * Simulates fetching all valid product IDs from the database.
     */
    private List<Long> getValidProductIdsFromDB() {
        List<Long> ids = new ArrayList<>();
        // Mock: valid IDs are 1001-1100
        for (long i = 1001; i <= 1100; i++) {
            ids.add(i);
        }
        return ids;
    }
}
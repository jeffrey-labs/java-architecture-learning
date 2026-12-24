package com.easy.javaarchitecturelearning.nosql.redis.case5;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
//import javax.annotation.Resource;
import java.util.Random;
import java.util.concurrent.TimeUnit;
/**
 *
 * Java implementation for cache avalanche prevention (randomized expiration + cluster deployment + circuit breaking)
 *
 * */
@Slf4j
@Component
public class RedisCacheUtil5 {

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    // Random offset range: 0~5 minutes (in seconds)
    private static final int RANDOM_EXPIRE_RANGE = 5 * 60;
    private static final Random RANDOM = new Random();

    /**
     * Sets a cache entry with a randomized expiration time to prevent cache avalanche.
     * @param key cache key
     * @param value cache value
     * @param baseExpireTime base expiration time in seconds
     */
    public void setCacheWithRandomExpire(String key, Object value, long baseExpireTime) {
        // Compute final expiration time: base time + random value in [0, RANDOM_EXPIRE_RANGE) seconds
        long finalExpireTime = baseExpireTime + RANDOM.nextInt(RANDOM_EXPIRE_RANGE);
        redisTemplate.opsForValue().set(key, value, finalExpireTime, TimeUnit.SECONDS);
        log.info("缓存设置成功，key={}，基础过期时间={}秒，最终过期时间={}秒",
                key, baseExpireTime, finalExpireTime);
    }

    // Basic cache operations (reusing previous methods)
    public Object getCache(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    public boolean exists(String key) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(key));
    }
}
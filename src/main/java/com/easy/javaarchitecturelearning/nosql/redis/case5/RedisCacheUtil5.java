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
 * Java实现 缓存雪崩（过期时间随机 + 集群部署 + 熔断）
 *
 * */
@Slf4j
@Component
public class RedisCacheUtil5 {

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    // 随机偏移量范围：0~5分钟（单位：秒）
    private static final int RANDOM_EXPIRE_RANGE = 5 * 60;
    private static final Random RANDOM = new Random();

    /**
     * 设置缓存（带随机过期时间，预防雪崩）
     * @param key 缓存Key
     * @param value 缓存值
     * @param baseExpireTime 基础过期时间（秒）
     */
    public void setCacheWithRandomExpire(String key, Object value, long baseExpireTime) {
        // 计算最终过期时间：基础时间 + 0~RANDOM_EXPIRE_RANGE秒的随机值
        long finalExpireTime = baseExpireTime + RANDOM.nextInt(RANDOM_EXPIRE_RANGE);
        redisTemplate.opsForValue().set(key, value, finalExpireTime, TimeUnit.SECONDS);
        log.info("缓存设置成功，key={}，基础过期时间={}秒，最终过期时间={}秒",
                key, baseExpireTime, finalExpireTime);
    }

    // 基础缓存操作（复用之前的方法）
    public Object getCache(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    public boolean exists(String key) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(key));
    }
}
package com.easy.javaarchitecturelearning.nosql.redis.case3;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
//import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

@Slf4j
@Component
public class RedisCacheUtilPlus {

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    // ==================== Basic Cache Operations ====================
    public void setCache(String key, Object value, long timeout, TimeUnit unit) {
        redisTemplate.opsForValue().set(key, value, timeout, unit);
    }

    public Object getCache(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    public boolean exists(String key) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(key));
    }

    // ==================== Core Distributed Lock Operations ====================
    /**
     * Acquires a distributed lock.
     * @param lockKey lock key (recommended format: lock:{businessKey})
     * @param requestId unique request identifier (prevents releasing another caller's lock)
     * @param expireTime lock expiration time in seconds (prevents deadlocks)
     * @return true if the lock was acquired, false otherwise
     */
    public boolean tryLock(String lockKey, String requestId, long expireTime) {
        // setIfAbsent = SETNX (atomic): sets the key only if it does not exist, ensuring mutual exclusion
        Boolean result = redisTemplate.opsForValue().setIfAbsent(
                lockKey, requestId, expireTime, TimeUnit.SECONDS
        );
        return Boolean.TRUE.equals(result);
    }

    /**
     * Releases a distributed lock.
     * @param lockKey lock key
     * @param requestId unique request identifier
     * @return true if the lock was released, false otherwise
     */
    public boolean releaseLock(String lockKey, String requestId) {
        try {
            // Verify the lock belongs to the current request before deleting (prevents releasing another request's lock)
            String currentRequestId = (String) redisTemplate.opsForValue().get(lockKey);
            if (requestId.equals(currentRequestId)) {
                return Boolean.TRUE.equals(redisTemplate.delete(lockKey));
            }
        } catch (Exception e) {
            log.error("释放分布式锁失败", e);
        }
        return false;
    }
}
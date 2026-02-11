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

    // ==================== 基础缓存操作 ====================
    public void setCache(String key, Object value, long timeout, TimeUnit unit) {
        redisTemplate.opsForValue().set(key, value, timeout, unit);
    }

    public Object getCache(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    public boolean exists(String key) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(key));
    }

    // ==================== 分布式锁核心操作 ====================
    /**
     * 获取分布式锁
     * @param lockKey 锁Key（建议格式：lock:{业务Key}）
     * @param requestId 请求唯一标识（避免释放别人的锁）
     * @param expireTime 锁过期时间（秒），防止死锁
     * @return 是否获取成功
     */
    public boolean tryLock(String lockKey, String requestId, long expireTime) {
        // setIfAbsent = SETNX（原子操作）：只有Key不存在时才设置，保证锁的互斥性
        Boolean result = redisTemplate.opsForValue().setIfAbsent(
                lockKey, requestId, expireTime, TimeUnit.SECONDS
        );
        return Boolean.TRUE.equals(result);
    }

    /**
     * 释放分布式锁
     * @param lockKey 锁Key
     * @param requestId 请求唯一标识
     * @return 是否释放成功
     */
    public boolean releaseLock(String lockKey, String requestId) {
        try {
            // 必须先判断锁是否属于当前请求，再删除（避免释放其他请求的锁）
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
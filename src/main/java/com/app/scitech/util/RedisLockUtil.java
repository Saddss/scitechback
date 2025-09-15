package com.app.scitech.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/**
 * Redis分布式锁工具类
 */
@Slf4j
@Component
public class RedisLockUtil {

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    private static final String LOCK_PREFIX = "lock:";
    private static final String UNLOCK_SCRIPT = 
            "if redis.call('get', KEYS[1]) == ARGV[1] then " +
            "return redis.call('del', KEYS[1]) " +
            "else return 0 end";

    /**
     * 尝试获取锁
     *
     * @param lockKey    锁的key
     * @param requestId  请求标识
     * @param expireTime 过期时间（秒）
     * @return 是否获取成功
     */
    public boolean tryLock(String lockKey, String requestId, long expireTime) {
        try {
            String key = LOCK_PREFIX + lockKey;
            Boolean result = redisTemplate.opsForValue().setIfAbsent(key, requestId, expireTime, TimeUnit.SECONDS);
            return Boolean.TRUE.equals(result);
        } catch (Exception e) {
            log.error("获取锁失败，lockKey: {}, requestId: {}", lockKey, requestId, e);
            return false;
        }
    }

    /**
     * 释放锁
     *
     * @param lockKey   锁的key
     * @param requestId 请求标识
     * @return 是否释放成功
     */
    public boolean releaseLock(String lockKey, String requestId) {
        try {
            String key = LOCK_PREFIX + lockKey;
            DefaultRedisScript<Long> script = new DefaultRedisScript<>();
            script.setScriptText(UNLOCK_SCRIPT);
            script.setResultType(Long.class);
            
            Long result = redisTemplate.execute(script, Collections.singletonList(key), requestId);
            return result != null && result == 1L;
        } catch (Exception e) {
            log.error("释放锁失败，lockKey: {}, requestId: {}", lockKey, requestId, e);
            return false;
        }
    }

    /**
     * 获取锁（阻塞式）
     *
     * @param lockKey     锁的key
     * @param requestId   请求标识
     * @param expireTime  过期时间（秒）
     * @param waitTime    等待时间（秒）
     * @param retryDelay  重试间隔（毫秒）
     * @return 是否获取成功
     */
    public boolean lock(String lockKey, String requestId, long expireTime, long waitTime, long retryDelay) {
        long startTime = System.currentTimeMillis();
        
        while (System.currentTimeMillis() - startTime < waitTime * 1000) {
            if (tryLock(lockKey, requestId, expireTime)) {
                return true;
            }
            
            try {
                Thread.sleep(retryDelay);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        
        return false;
    }

    /**
     * 获取锁（默认参数）
     *
     * @param lockKey   锁的key
     * @param requestId 请求标识
     * @return 是否获取成功
     */
    public boolean lock(String lockKey, String requestId) {
        return lock(lockKey, requestId, 30, 10, 100);
    }
}

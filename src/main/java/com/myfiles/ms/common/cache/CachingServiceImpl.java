package com.myfiles.ms.common.cache;

import java.util.concurrent.TimeUnit;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.RequiredArgsConstructor;

/**
 * This class is the implementation of CachingService.
 * It provides Redis-backed caching operations.
 * 
 * @author ROHAN
 */
@Service
@RequiredArgsConstructor
public class CachingServiceImpl<T> implements CachingService<T> {

    private final RedisTemplate<String, T> redisTemplate;

    /**
     * Adds the data into Redis cache with default 1 hour expiry.
     *
     * @param key   the cache key
     * @param value the value to store
     */
    @Override
    public void put(String key, T value) {
        redisTemplate.opsForValue().set(key, value, 1, TimeUnit.HOURS);
    }

    /**
     * Adds the data into Redis cache with specified expiry.
     *
     * @param key   the cache key
     * @param value the value to store
     * @param hour  expiry time in hours
     */
    @Override
    public void put(String key, T value, int hour) {
        redisTemplate.opsForValue().set(key, value, hour, TimeUnit.HOURS);
    }

    /**
     * Removes the data from Redis cache.
     *
     * @param key the cache key
     * @return true if deletion was successful, false if key was invalid
     */
    @Override
    public boolean remove(String key) {
        if (StringUtils.hasText(key)) {
            Boolean result = redisTemplate.delete(key);
            return result != null && result;
        }
        return false;
    }

    /**
     * Retrieves the data from Redis cache.
     *
     * @param key         the cache key
     * @param targetClass the expected class of the value
     * @return the cached value or null if not found
     */
    @Override
    public T get(String key, Class<T> targetClass) {
        return redisTemplate.opsForValue().get(key);
    }
}

package com.myfiles.ms.common.cache;

/**
 * Caching service interface for storing, retrieving, and removing objects in cache.
 *
 * @author ROHAN
 */
public interface CachingService<T> {

    /**
     * Store the object in cache.
     *
     * @param key   the cache key
     * @param value the object to store
     */
    void put(String key, T value);

    /**
     * Store the object in cache with expiration.
     *
     * @param key   the cache key
     * @param value the object to store
     * @param hour  time to live in hours
     */
    void put(String key, T value, int hour);

    /**
     * Remove the object from cache.
     *
     * @param key the cache key
     * @return true if removal was successful, false otherwise
     */
    boolean remove(String key);

    /**
     * Retrieve the object from cache.
     *
     * @param key         the cache key
     * @param targetClass the class of the object to retrieve
     * @return the cached object, or null if not found
     */
    T get(String key, Class<T> targetClass);
}

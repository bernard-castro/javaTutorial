package com.company.apple.exercise.cache;


/**
 * Interface of code exercise #1
 * <p>
 * Guarantee that there is a single instance of the cache
 * Guarantee the type safety of the elements stored in the cache
 * Guarantee the thread safety of the cache
 *
 * @param <K> The generic type of the key for the cache
 * @param <V> The generic type of the value for the cache
 * @author Bernard Castro
 */
public interface Cache<K extends Object, V extends Object> {

    /**
     * Populates the cache object
     *
     * @param key   The type safe key object
     * @param value The type safe value object
     */
    void put(final K key, final V value);

    /**
     * Retrieves an entry from cache object
     *
     * @param key The type safe key object
     * @return The type safe value object
     */
    V get(final K key);
}

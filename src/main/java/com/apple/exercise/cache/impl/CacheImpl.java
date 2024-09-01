package com.apple.exercise.cache.impl;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import com.apple.exercise.cache.Cache;

/**
 * Implementation of Cache interface
 * 
 * DESIGN CONSIDERATIONS:
 * 
 * 1. Singleton of cache - Since we cannot make a static reference to the 
 *    non-static type K and V, I was forced to make the cache non-static.  
 *    To resolve this issue, a Map<KeyValuePairClass, Object> cacheInstancesMap 
 *    was created instead for storing one or many cache/s. The private class 
 *    KeyValuePairClass uniquely identifies the cache.  The get instance will
 *    then retrieve the cache if existing in Map or create a new one if 
 *    it does not exists.
 * 2. Generics was used to implement type safety and the interface was 
 *    slightly changed.
 * 3. LinkedHashMap was preferred over ConcurrentHashMap for thread safety
 *    since MAX_CAPACITY is also handled.
 * 4. Load factor used is the recommended, 0.75
 * 
 * LIMITATIONS:
 * 
 * 1. For #2 DESIGN CONSIDERATIONS, the following statement or line of code:
 *    CacheImpl<K, V> rv = (CacheImpl<K, V>) cacheInstancesMap.get(keyValueObj);
 *    gives a warning of "unchecked cast fromObject to CacheImpl<K, V>.  Since
 *    this is from the Map<KeyValuePairClass, Object> cacheInstancesMap
 *    and not the cache itself, the requirement for this exercise was 
 *    still met. This serves as a workaround since we cannot make the
 *    cache static.
 * 2. Maximum capacity is hard-coded, 25.
 * 
 * @param <K> The generic type of the key for the cache
 * @param <V> The generic type of the value for the cache
 */
public class CacheImpl<K, V> implements Cache<K, V> {

    /** The default max capacity(power of two) if not specified in constructor */
    private static final int MAXIMUM_CAPACITY = 25;

    /** The default load factor if not specified in constructor. */
    private static final float DEFAULT_LOAD_FACTOR = 0.75f;

    /** The cache member variable */
    private Map<K, V> cache;

    /** The cache instances map */
    private static Map<KeyValuePairClass, Object> cacheInstancesMap = new HashMap<KeyValuePairClass, Object>();

    /**
     * Only method to invoke for creating an instance
     * 
     * @param keyClass The type of key that will be used in the cache
     * @param valueClass The type of value that will be used in the cache
     * 
     * @return Either an existing or newly created cache
     */
    public static synchronized <K, V> CacheImpl<K, V> getInstance(Class<K> keyClass,
            Class<V> valueClass) {

        KeyValuePairClass keyValueObj = new KeyValuePairClass(keyClass, valueClass);

        @SuppressWarnings("unchecked")
		CacheImpl<K, V> cacheInstance = (CacheImpl<K, V>) cacheInstancesMap.get(keyValueObj);
        if (cacheInstance == null) {
            cacheInstance = (CacheImpl<K, V>) new CacheImpl<K, V>();
            cacheInstancesMap.put(keyValueObj, cacheInstance);
        }
        return cacheInstance;

    }

    /**
     * Default Constructor
     */
    @SuppressWarnings("serial")
    private CacheImpl() {
        cache = new LinkedHashMap<K, V>(MAXIMUM_CAPACITY + 1, DEFAULT_LOAD_FACTOR, true) {

            // Remove the eldest entry if the size of the cache exceeds the maximum size
            // This method is called just after a new entry has been added
            public boolean removeEldestEntry(Map.Entry<K, V> eldest) {
                return size() > MAXIMUM_CAPACITY;
            }
        };
    }

    /**
     * {@inheritDoc}
     */
    public void put(K key, V value) {
        cache.put(key, value);
    }

    /**
     * {@inheritDoc}
     */
    public V get(K key) {
        return cache.get(key);
    }

    /**
     * Retrieves the size of the cache
     * 
     * @return The integer value of the cache size
     */
    public int size() {
        return cache.size();
    }

    /**
     * Removes an entry from cache object
     * 
     * @param value The type safe key object to be removed
     * @return The type safe value object that was removed
     */
    public V remove(K key) {
        return cache.remove(key);
    }

    //========================PRIVATE METHODS==============================//

    /*
     * Class to store a unique representation of 
     * the types of the key and value of the cache
     */
    private static class KeyValuePairClass {

        final Class<?> keyClass;
        final Class<?> valueClass;

        public KeyValuePairClass(Class<?> keyParamClass, Class<?> valueParamClass) {
            this.keyClass = keyParamClass;
            this.valueClass = valueParamClass;
        }

        @Override
        public boolean equals(Object other) {
            if (other == null || !(other instanceof KeyValuePairClass)) {
                return false;
            }
            return this.keyClass.equals(((KeyValuePairClass) other).keyClass)
                    && this.valueClass.equals(((KeyValuePairClass) other).valueClass);
        }

        @Override
        public int hashCode() {
            return keyClass.hashCode() ^ valueClass.hashCode();
        }
    }

}

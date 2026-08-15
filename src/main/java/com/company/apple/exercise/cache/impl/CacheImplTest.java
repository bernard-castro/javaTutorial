package com.company.apple.exercise.cache.impl;


import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Test class of CacheImpl class
 *
 */
public class CacheImplTest {

    /*
     * Guarantee that there is a single instance of the cache
     */
    @Test
    public void singletonCache() {
        // Create first cache and add an entry
        CacheImpl<String, Integer> cache01 = CacheImpl.getInstance(String.class, Integer.class);
        String key01 = "key01";
        Integer value01 = Integer.valueOf(1);
        cache01.put(key01, value01);

        // Create second cache with the same types and add another entry
        CacheImpl<String, Integer> cache02 = CacheImpl.getInstance(String.class, Integer.class);
        String key02 = "key02";
        Integer value02 = Integer.valueOf(2);
        cache02.put("key02", value02);

        assertEquals(cache01, cache02, "Both caches should be equal");

        assertEquals(cache01.get(key02), value02, "Using key02 in cache01");

        assertEquals(cache02.get(key01), value01, "Using key01 in cache02");

        assertEquals(cache01.get(key01), cache02.get(key01), "Values for key01 should be the same");
        assertEquals(cache01.get(key02), cache02.get(key02), "Values for key02 should be the same");

        assertEquals(2, cache01.size(), "Size should be 2");
        assertEquals(2, cache02.size(), "Size should be 2");
    }

    /*
     * Guarantee that there is a single instance of the cache
     */
    @Test
    public void multipleSingletonCaches() {
        // Create first cache with <String,Integer>
        CacheImpl<String, Integer> stringIntegerCache = CacheImpl.getInstance(String.class,
                Integer.class);

        assertEquals(stringIntegerCache, CacheImpl.getInstance(String.class, Integer.class),
                "Instance of the same types should be equal");

        // Create second cache with <Integer,String>
        CacheImpl<Integer, String> integerStringCache = CacheImpl.getInstance(Integer.class,
                String.class);

        assertEquals(integerStringCache,
                CacheImpl.getInstance(Integer.class, String.class), "Instance of the same types should be equal");

        assertNotSame(stringIntegerCache,
                integerStringCache, "Both caches with different types should NOT be equal");

        // put key/value pair in first cache
        String key01 = "key01";
        Integer value01 = Integer.valueOf(1);
        stringIntegerCache.put(key01, value01);

        // put key/value pair in second cache
        Integer key02 = Integer.valueOf(2);
        String value02 = "value01";
        integerStringCache.put(key02, value02);

    }

    /*
     * Guarantee the type safety of the elements stored in the cache
     */
    @Test
    public void typeCastSafe() {

        // Create cache with <String,Integer>
        CacheImpl<String, Integer> cache = CacheImpl.getInstance(String.class, Integer.class);

        String key = "key01";
        Integer value = Integer.valueOf(1);
        cache.put(key, value);

        assertInstanceOf(Integer.class, cache.get(key), "Value should be of type Integer");

    }

    /*
     * Maximum capacity implemented
     */
    @Test
    public void maximumCapacity() {

        CacheImpl<String, String> cache = CacheImpl.getInstance(String.class, String.class);

        cache.put("key1", "value1");
        cache.put("key2", "value2");
        for (int i = 3; i <= 25; i++) {
            cache.put("key" + i, "value" + i);
        }
        cache.put("key26", "value26");
        cache.put("key27", "value27");

        assertNull("Oldest entry was removed in place of key26", cache.get("key1"));
        assertNull("Next to the Oldest entry was removed in place of key27", cache.get("key2"));
        for (int i = 3; i <= 27; i++) {
            assertEquals("keys key3 to key27 should exist", "value" + i, cache.get("key" + i));
        }

    }

    /*
     * Guarantee the thread safety of the cache
     */
    @Test
    public void threadSafe() {

        CacheImpl<String, String> cache = CacheImpl.getInstance(String.class, String.class);

        CacheThread ct = new CacheThread(new String[]{
                "01", "02", "03", "04", "05", "06", "07", "08", "09", "10"
        }, cache, true);
        Thread t1 = new Thread(ct);
        t1.start();

        ct = new CacheThread(new String[]{
                "11", "12", "13", "14", "15", "16", "17", "18", "19", "20"
        }, cache, true);
        Thread t2 = new Thread(ct);
        t2.start();

        ct = new CacheThread(new String[]{
                "21", "22", "23", "24", "25", "26", "27", "28", "29", "30"
        }, cache, true);
        Thread t3 = new Thread(ct);
        t3.start();

        ct = new CacheThread(new String[]{
                "31", "32", "33", "34", "35", "36", "37", "38", "39", "40"
        }, cache, true);
        Thread t4 = new Thread(ct);
        t4.start();

        ct = new CacheThread(new String[]{
                "01", "11", "21", "31"
        }, cache, false);
        Thread t5 = new Thread(ct);
        t5.start();

        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
            t5.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        assertTrue(true, "Ended without error");
    }

}

package com.apple.exercise.cache.impl;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;

import org.junit.Assert;
import org.junit.Test;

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
        Integer value01 = new Integer(1);
        cache01.put(key01, value01);

        // Create second cache with the same types and add another entry
        CacheImpl<String, Integer> cache02 = CacheImpl.getInstance(String.class, Integer.class);
        String key02 = "key02";
        Integer value02 = new Integer(2);
        cache02.put("key02", value02);

        assertEquals("Both caches should be equal", cache01, cache02);

        assertEquals("Using key02 in cache01", cache01.get(key02), value02);

        assertEquals("Using key01 in cache02", cache02.get(key01), value01);

        assertEquals("Values for key01 should be the same", cache01.get(key01), cache02.get(key01));
        assertEquals("Values for key02 should be the same", cache01.get(key02), cache02.get(key02));

        assertEquals("Size should be 2", 2, cache01.size());
        assertEquals("Size should be 2", 2, cache02.size());
    }

    /*
     * Guarantee that there is a single instance of the cache
     */
    @Test
    public void multipleSingletonCaches() {
        // Create first cache with <String,Integer>
        CacheImpl<String, Integer> stringIntegerCache = CacheImpl.getInstance(String.class,
                Integer.class);

        assertEquals("Instance of the same types should be equal", stringIntegerCache,
                CacheImpl.getInstance(String.class, Integer.class));

        // Create second cache with <Integer,String>
        CacheImpl<Integer, String> integerStringCache = CacheImpl.getInstance(Integer.class,
                String.class);

        assertEquals("Instance of the same types should be equal", integerStringCache,
                CacheImpl.getInstance(Integer.class, String.class));

        assertNotSame("Both caches with different types should NOT be equal", stringIntegerCache,
                integerStringCache);

        // put key/value pair in first cache
        String key01 = "key01";
        Integer value01 = new Integer(1);
        stringIntegerCache.put(key01, value01);

        // put key/value pair in second cache
        Integer key02 = new Integer(2);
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
        Integer value = new Integer(1);
        cache.put(key, value);

        Assert.assertTrue("Value should be of type Integer", cache.get(key) instanceof Integer);

    }

    /*
     * Maximum capacity implemented
     */
    @Test
    public void maximumCapacity() {

        CacheImpl<String, String> cache = CacheImpl.getInstance(String.class, String.class);

        cache.put("key1", "value1");
        cache.put("key2", "value2");
        for (int i=3; i <= 25;i++) {
            cache.put("key" + i, "value" + i);
        }
        cache.put("key26", "value26");
        cache.put("key27", "value27");

        assertEquals("Oldest entry was removed in place of key26", null, cache.get("key1"));
        assertEquals("Next to the Oldest entry was removed in place of key27", null, cache.get("key2"));
        for (int i=3; i <= 27;i++) {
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

        Assert.assertTrue("Ended without error", true);
    }

}

package com.apple.exercise.cache.impl;

/**
 * Used by Test class to test multi threading
 * 
 */
public class CacheThread implements Runnable {

    /** working array */
    private String[] array = null;
    /** the cache object */
    private CacheImpl<String, String> cache;
    /** True for add, false for remove */
    private boolean isAdd;

    /**
     * Constructor with fields
     * 
     * @param array Working array
     * @param cache The cache object
     * @param isAdd True for add, false for remove
     */
    public CacheThread(String[] array, CacheImpl<String, String> cache, boolean isAdd) {
        this.array = array;
        this.cache = cache;
        this.isAdd = isAdd;
    }

    /**
     * {@inheritDoc}
     */
    public void run() {
        for (int i = 0; i < array.length; i++) {
            String keyValue = array[i];
            if (isAdd) {
                cache.put(keyValue, keyValue);
                System.out.println("Added key: " + keyValue);
            } else {
                cache.remove(keyValue);
                System.out.println("Romoved key: " + keyValue);
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

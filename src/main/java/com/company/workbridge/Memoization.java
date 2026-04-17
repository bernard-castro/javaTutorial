package com.company.workbridge;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/*
 * Memoization consist in caching the results of functions in order
 * to speed them up when they are called several times with the same argument.
 * The first call implies computing and storing the result in memory before
 * returning it. Subsequent calls with the same parameter imply only
 * fetching the previously stored value and returning it.
 */
public class Memoization {

    private static Map<Integer, Integer> cache = new ConcurrentHashMap<>();

    public static Integer doubleValue(Integer x) {
        return cache.computeIfAbsent(x, y -> y * 2);
    }

    public static void main(String[] args) {
        new Memoization().automaticMemoizationExample();
    }

    Integer longCalculation(Integer x) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException ignored) {
        }
        return x * 2;
    }

    Function<Integer, Integer> f = this::longCalculation;
    Function<Integer, Integer> g = Memoizer.memoize(f);

    void automaticMemoizationExample() {
        long startTime = System.currentTimeMillis();
        Integer result1 = g.apply(1);
        long time1 = System.currentTimeMillis() - startTime;
        startTime = System.currentTimeMillis();
        Integer result2 = g.apply(1);
        long time2 = System.currentTimeMillis() - startTime;
        System.out.println(result1);
        System.out.println(result2);
        System.out.println(time1);
        System.out.println(time2);
    }
}

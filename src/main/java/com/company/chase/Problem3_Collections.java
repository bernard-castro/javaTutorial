package com.company.chase;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class Problem3_Collections {

    public static void main(String[] args) {

        new Problem3_Collections().collectionFun();
    }

    public void collectionFun() {
        Random random = new Random();
        List<Integer> list1 = new ArrayList<Integer>();
        Map<Integer, Integer> map = new HashMap<>();
        // Requirements: Generate 100 random numbers between 1-1000.
        int count = 100;
        for (int i = 1; i <= count; i++) {
//            map.put(i, ((int) (Math.random() * 1000) + 1));
//            list1.add((int) (Math.random() * 1000) + 1);
            map.put(i, (random.nextInt(100) + 1));
            list1.add(random.nextInt(100) + 1);
        }
        System.out.println("map.size(): " + map.size());
//        map.forEach((k,v) -> {
//            System.out.println("k: " + k + " v: " + v);
//            
//        });
        // Put the numbers into a Map. Then move them to a Set.
        Set<Integer> set = new HashSet<>();
        set.addAll(map.values());
        System.out.println("set.size(): " + set.size());

        // Then move the numbers into a List. Then sort the numbers.
        List<Integer> list2 = new ArrayList<>();
        list2.addAll(set);
        //Collections.sort(list2);
        Collections.sort(list2, (i1, i2) -> i2.compareTo(i1));

        // Finally output the numbers, with one number on every row
//        list2.forEach(i -> {
//            System.out.println(i);
//        });
        list2.forEach(System.out::println);
    }
}

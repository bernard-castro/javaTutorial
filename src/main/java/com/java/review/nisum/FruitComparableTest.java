package com.java.review.nisum;

import java.util.*;
import java.util.stream.Collectors;

public class FruitComparableTest {

    public static void main(String[] args) {
        // input: "apple", "orange","apple", "grapes","orange","apple" .
        // output: apple-3, orange-2, grapes -1
        List<String> fruits = Arrays.asList("apple", "orange", "apple", "grapes", "orange", "apple");
        Map<String, Integer> map = new HashMap<>();
        for (String fruit : fruits) {
            if (map.containsKey(fruit)) {
                map.put(fruit, map.get(fruit) + 1);
            } else {
                map.put(fruit, 1);
            }
        }
        System.out.println(map);

        List<FruitComparable> list = map.keySet().stream().map(k -> new FruitComparable(k, map.get(k))).collect(Collectors.toList());
        Collections.sort(list);
        System.out.println("comparableList: " + list);
    }
}

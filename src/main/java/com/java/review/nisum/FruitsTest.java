package com.java.review.nisum;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FruitsTest {

    public static void main(String[] args) {
        // input: "apple", "orange","apple", "grapes","orange","apple" .
        // output: apple-3, orange-2, grapes -1
        List<String> fruits = Arrays.asList("apple", "orange", "apple", "grapes", "orange", "apple");
        // Good
        Map<String, Integer> map = new HashMap<>();
        fruits.forEach(fruit -> {
            if (map.containsKey(fruit)) {
                map.put(fruit, map.get(fruit) + 1);
            } else {
                map.put(fruit, 1);
            }
        });

        List<Fruit> list = map.keySet().stream().map(k -> new Fruit(k, map.get(k))).collect(Collectors.toList());
        list.sort((o1, o2) -> Integer.compare(o2.getCount(), o1.getCount()));
        System.out.println("list: " + list);

        // Better
        Map<String, Long> countedMap = Arrays.asList("apple", "orange", "apple", "grapes", "orange", "apple").stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("countedMap: " + countedMap);
        List<Map.Entry<String, Long>> sortedList = countedMap.entrySet().stream().sorted((o1, o2) -> Long.compare(o2.getValue(), o1.getValue())).collect(Collectors.toList());
        System.out.println("sortedList: " + sortedList);

        // Best
        List<Map.Entry<String, Long>> countedList = List.of("apple", "orange", "apple", "grapes", "orange", "apple")
                .stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().sorted((o1, o2) -> Long.compare(o2.getValue(), o1.getValue()))
                .collect(Collectors.toList());
        System.out.println("countedList: " + countedList);

    }
}

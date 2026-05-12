package com.others.versioncomparison.version21;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

public class SequencedCollectionEx {

    public static void main(String[] args) {
        // Java 17
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);

        System.out.println(list.get(0));
        System.out.println(list.get(list.size() - 1));
        System.out.println("list 21: " + list.getFirst());
        System.out.println("list 21: " + list.getLast());
        System.out.println("list 21: " + list.reversed());
        System.out.println("list 21: " + list);
        System.out.println("list 21: " + list.removeFirst());
        System.out.println("list 21: " + list);
        list.addFirst(1);
        System.out.println("list 21: " + list);


        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);

        System.out.println(set.iterator().next());
        System.out.println("set 21: " + set.getFirst());
        System.out.println("set 21: " + set.getLast());
        System.out.println("set 21: " + set.reversed());
        System.out.println("set 21: " + set);
        System.out.println("set 21: " + set.removeFirst());
        System.out.println("set 21: " + set);
        set.addFirst(1);
        System.out.println("set 21: " + set);

        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
        map.put("1", 11);
        map.put("2", 22);
        map.put("3", 33);

        System.out.println("map 21: " + map);
        System.out.println("map 21: " + map.get("1"));
        System.out.println("map 21: " + map.firstEntry());
        System.out.println("map 21: " + map.lastEntry());
        System.out.println("map 21: " + map.reversed());
        System.out.println("map 21: " + map);
        System.out.println("map 21: " + map.sequencedKeySet());
        System.out.println("map 21: " + map.sequencedValues());
        System.out.println("map 21: " + map.sequencedEntrySet());
        System.out.println("map 21: " + map.sequencedEntrySet().removeFirst());
        System.out.println("map 21: " + map);
        map.putFirst("1", 11);
        System.out.println("map 21: " + map);

    }

}

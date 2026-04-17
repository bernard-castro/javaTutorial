package com.others.versioncomparison.version08;

import java.util.ArrayList;
import java.util.List;

public class NullStream {

    public static void main(String[] args) {
        List<String> list = new ArrayList<String>();
        System.out.println("Empty list:");
        list.stream().forEach(s -> {
            System.out.println(s);
        });
        System.out.println("Non-empty list:");
        list.add("Hello");
        list.add("There");
        list.add(null);
        list.stream().forEach(s -> {
            System.out.println(s);
        });
        System.out.println("Null list:");
        list = null;
        list.stream().forEach(s -> {
            System.out.println(s);
        });
    }
}

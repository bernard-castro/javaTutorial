package com.company.infosys;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FindDuplicates {
    public static void main(String[] args) {
        new FindDuplicates().method1(List.of(1, 3, 2, 4, 5, 2, 3));
        new FindDuplicates().method2(List.of(1, 3, 2, 4, 5, 2, 3));
    }

    private void method1(List<Integer> integers) {
        final Data data = new Data();
        integers.stream().sorted().forEach(i -> {
            if (i == data.previousValue) {
                System.out.println("method1: duplicates: " + i);
            }
            data.previousValue = i;
        });
    }

    private void method2(List<Integer> integers) {
        final Set<Integer> set = new HashSet<>();
        List<Integer> duplicates = integers.stream().filter(i -> !set.add(i)).toList();
        System.out.println("method2: duplicates: " + duplicates);
    }
}

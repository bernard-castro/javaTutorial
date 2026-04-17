package com.company.morganstanley;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FindMissingNumber {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(9, 1, 3, 5, 8, 6, 4, 2, 0);
//        Collections.sort(list);
//        if (list.get(0) != 0) {
//            System.out.println("0 is the missing number.");
//        } else {
//            for (int i : list) {
//                if (list.get(i)+1 != list.get(i+1)) {
//                    System.out.println((list.get(i)+1) + " is the missing number.");
//                    break;
//                }
//            }
//        }
        Map<Integer, Boolean> map = new HashMap<>();
        for (int i = 0; i < 100; i++) {
            map.put(i, false);
        }
        for (int i : list) {
            map.put(i, true);
        }
        System.out.println(map.containsValue(false));
    }
}

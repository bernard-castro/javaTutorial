package com.java.review;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class IsNumberDoubleTheValueOfAnother {

    public static void main(String[] args) {
        int[] intArr = new int[]{4, 3, 2, 1};
        System.out.println(checkDouble(intArr));
        }

    public static boolean checkDouble(int[] arr) {
        Set<Integer> set = Arrays.stream(arr).boxed().collect(Collectors.toSet());
        for (int i : arr) {
            if (set.contains(i * 2)) {
                return true;
            }
        }
        return false;
    }

}

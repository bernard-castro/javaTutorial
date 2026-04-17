package com.company.codility;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

class SampleTest {

    public int solution(int[] A) {
        Set<Integer> set = Arrays.stream(A).boxed().collect(Collectors.toSet());
        for (int i = 1; i < Integer.MAX_VALUE; i++) {
            boolean exists = set.contains(i);
            if (!exists) {
                return i;
            }
        }
        return 0;
        // write your code in Java SE 8
    }

    //support@codility.com

    public static void main(String[] args) {
        SampleTest test = new SampleTest();
        int[] A = new int[]{-1, 0, 2, 4, 5, 6, 7, 8, 9, 0};
        System.out.println(test.solution(A));
    }
}

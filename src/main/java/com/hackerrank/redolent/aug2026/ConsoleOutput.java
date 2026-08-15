package com.hackerrank.redolent.aug2026;

import java.util.*;
import java.util.function.Function;

public class ConsoleOutput {
    static void actualMethod() {
        Function<List<Integer>, Integer> function = x -> x
                .stream()
                .map(i -> i * 2)
                .mapToInt(i -> i)
                .distinct()
                .sum();
        Function<Integer, Integer> function2 = x -> x * 10;
        Function<Integer, Integer> function3 = x -> x * 100;
        int len = function
                .andThen(function2)
                .andThen(function3)
                .apply(Arrays.asList(1, 2, 2));
        System.out.println(len);
    }

    static void main(String[] args) {
        actualMethod();
        System.out.println("- - - - - - - - - - - - - -");
        List<Integer> inputList = Arrays.asList(1, 2, 2);

        // Procedural pipeline execution replacing .andThen() composition
        int step1Result = calculateDistinctSumOfDoubles(inputList);
        int step2Result = multiplyByTen(step1Result);
        int len = multiplyByHundred(step2Result);

        System.out.println(len); // Output: 6000
    }


    // Step 1: Imperative equivalent of 'function'
    public static int calculateDistinctSumOfDoubles(List<Integer> list) {
        // Multiply by 2 and collect into a list
        List<Integer> doubledList = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            doubledList.add(list.get(i) * 2);
        }

        // Filter for distinct elements using a Set
        Set<Integer> distinctSet = new HashSet<>();
        for (int i = 0; i < doubledList.size(); i++) {
            distinctSet.add(doubledList.get(i));
        }

        // Calculate the sum
        int sum = 0;
        for (Integer num : distinctSet) {
            sum += num;
        }

        return sum;
    }

    // Step 2: Imperative equivalent of 'function2'
    public static int multiplyByTen(int x) {
        return x * 10;
    }

    // Step 3: Imperative equivalent of 'function3'
    public static int multiplyByHundred(int x) {
        return x * 100;
    }

}

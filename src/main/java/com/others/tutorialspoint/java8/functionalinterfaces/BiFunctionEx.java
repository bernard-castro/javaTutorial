package com.others.tutorialspoint.java8.functionalinterfaces;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;

public class BiFunctionEx {

    public static void main(String[] args) {

        // take two Integers and return an Double
        BiFunction<Integer, Integer, Double> func2 = (x1, x2) -> Math.pow(x1, x2);
        Double result2 = func2.apply(2, 4);
        System.out.println(result2); // 16.0

        // take two Integers and return a List<Integer>
        BiFunction<Integer, Integer, List<Integer>> func3 = (x1, x2) -> List.of(x1 + x2);
        List<Integer> result3 = func3.apply(2, 3);
        System.out.println(result3);

    }

}
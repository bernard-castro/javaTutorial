package com.others.tutorialspoint.java8.functionalinterfaces;

import java.util.function.Function;

public class FunctionEx {

    public static void main(String[] args) {

        // Function which takes in a number
        // and returns half of it
        Function<Integer, Double> half = a -> a / 2.0;

        // apply the function to get the result
        System.out.println(half.apply(10));
    }

}
package com.others.tutorialspoint.java8.functionalinterfaces;

import java.util.function.DoubleFunction;

public class DoubleFunctionEx {

    public static void main(String[] args) {

        DoubleFunction<String> df = d -> d + " is now a string";

        System.out.println(df.apply(0.5));
    }

}

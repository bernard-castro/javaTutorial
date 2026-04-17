package com.others.tutorialspoint.java8.functionalinterfaces;

import java.util.function.BooleanSupplier;

public class BooleanSupplierEx {

    public static void main(String[] args) {

        BooleanSupplier supplier1 = () -> (false);
        System.out.println(supplier1.getAsBoolean());

        BooleanSupplier supplier2 = () -> "Java".equals("Java");
        System.out.println(supplier2.getAsBoolean());

    }

}
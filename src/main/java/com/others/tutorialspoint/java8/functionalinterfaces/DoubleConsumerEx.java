package com.others.tutorialspoint.java8.functionalinterfaces;

import java.util.function.DoubleConsumer;

public class DoubleConsumerEx {

    public static void main(String[] args) {

        // void accept(double value)
        // Create a DoubleConsimer Instance
        DoubleConsumer display1 = a -> System.out.println(a * 10);

        // using accept() method
        display1.accept(3);

        // default DoubleConsumer andThen(DoubleConsumer after)

        // Create a DoubleConsimer Instance
        DoubleConsumer mul = a -> {
            a /= 2;
            System.out.println(a);
        };
        DoubleConsumer display2 = a -> System.out.println(a * 10);

        // using addThen() method
        DoubleConsumer composite = mul.andThen(display2);
        composite.accept(3);

    }

}

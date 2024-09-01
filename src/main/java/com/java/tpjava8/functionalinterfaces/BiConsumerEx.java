package com.java.tpjava8.functionalinterfaces;

import java.util.function.BiConsumer;

public class BiConsumerEx {

	public static void main(String args[]) {
		BiConsumer<Integer, Integer> addTwo = (x, y) -> System.out.println(x + y);
		addTwo.accept(1, 2);
	}

}
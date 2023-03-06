package com.java.tpjava8.functionalinterfaces;

import java.util.function.DoubleBinaryOperator;

// DoubleBinaryOperator<T> extends BiFunction<T,T,T>
public class DoubleBinaryOperatorEx {

	public static void main(String args[]) {

		DoubleBinaryOperator d = (x, y) -> x * y;
		System.out.println(d.applyAsDouble(0.23, 0.45));
	}

}
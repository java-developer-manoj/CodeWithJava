package com.nit.java8features.functionalinterface;

import java.util.function.BiConsumer;

/*
 * BiConsumer it is a predefined functional interface from java.util.function
 * 
 * BiConsumer method takes 2 parameters one is T type and one more R type
 * 
 * return type of this method is void
 * 
 * method name is accept
 * 
 */
public class BiConsumerExample {
	public static void main(String[] args) {

		BiConsumer<Integer, Integer> bc = (num1, num2) -> System.out.println(num1 * num2);
		bc.accept(10, 10);

	}

}

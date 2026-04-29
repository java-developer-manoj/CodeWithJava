package com.nit.java8features.functionalinterface;

import java.util.function.BiPredicate;

/*
 * BiPredicate is a predefined functional interface available in java.util.function
 * 
 * BiPredicate having test method it will take T type and U type parameters
 * 
 * Return type of this method is boolean
 * 
 */

public class BiPredicateExample {

	public static void main(String[] args) {

		BiPredicate<Integer, String> bi = (num, str) -> str.length() == num;
		boolean test = bi.test(5, "Manoj");
		System.out.println(test);

	}

}

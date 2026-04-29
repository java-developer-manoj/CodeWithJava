package com.nit.java8features.functionalinterface;

import java.util.function.Function;

/*
 * It is a predefined functional interface from java.util.function
 * 
 *
 *  T is method argument/parameter and R is Return type of that method 
 * 
 * whenever we create an object 1st one is method parameter 2nd one is method return type
 * 
 * this method will take only one argument T type
 * 
 * it will return  R type
 *
 * 
 * the method name is apply
 * 
 */

public class FunctionExample {
	public static void main(String[] args) {
		Function<String, Integer> f = str-> str.length();
		Integer apply1 = f.apply("International");
		System.out.println(apply1);

		Function<Integer, Integer> f1 = (num) -> (num * num);
		Integer apply2 = f1.apply(12);
		System.out.println(apply2);

		Function<String, Boolean> f2 = str -> str.length() == 5;
		Boolean apply3 = f2.apply("Kumar");
		System.out.println(apply3);

	}

}

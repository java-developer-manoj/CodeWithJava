package com.nit.java8features.functionalinterface;

import java.util.function.BiFunction;
import java.util.function.Function;

/*
 * BiFunction it is a predefined functional interface from java.util.function
 * 
 * BiFunction method takes 2 parameters one is T type and one more U type
 * 
 * return type of this method is R type it is given by user 
 * 
 * whenever we create an object fist and 2nd are method parameters and third one is return type of this method
 * 
 * method name is apply
 * 
 */
public class BiFunctionExample {
	public static void main(String[] args) {

		BiFunction<String, String, Integer> bf = (str1, str2) -> str1.length() + str2.length();

		Integer apply = bf.apply("Manoj", "Varma");
		System.out.println(apply);
		
		Function<Integer,String> f=(num)->"Result :"+num;
		
		BiFunction<String, String, String> andThen = bf.andThen(f);
		
		String apply2 = andThen.apply("Manoj", "Varma");
		System.out.println(apply2);
		
	}

}

package com.nit.java8features.stream;

import java.util.stream.Stream;

public class Stream_TakeWhile {

	public static void main(String[] args) {
		// takeWhile it return upto that number based on the condition
     
		Stream<Integer> numbers = Stream.of(10, 11, 9, 13, 2, 1, 100);
		numbers.takeWhile(num -> num > 9).forEach(n -> System.out.println(n));
		System.out.println("-------------------");
		numbers = Stream.of(10,	 25, 87, 18, 2, 3, 4, 5);
		numbers.takeWhile(num -> num > 2).forEach(n -> System.out.println(n));

		System.out.println("---------------------");
		numbers = Stream.of(14,45, 24, 56, 48, 65, 75, 40, 62);

		numbers.takeWhile(num -> num < 56).forEach(num -> System.out.println(num));

		System.out.println("---------------------");

		Stream<String> stream = Stream.of("Ravi", "Ankit", "Rohan", "Aman", "Ravish");

		stream.takeWhile(str -> str.charAt(0) == 'R').forEach(System.out::println);
	}
}

package com.nit.java8features.functionalinterface;

import java.util.function.Predicate;

/*
 * it is a predefined functional interface available in java.util.function
 * 
 * this method will take only one argument T type
 * 
 * it will return boolean 
 * 
 * the method name is test
 * 
 */
public class PredicateExample {


	public static void main(String[] args) {


		Predicate<Integer> p = num -> num % 2 == 0;

		boolean test1 = p.test(100);
		boolean test2 = p.test(101);
		System.out.println(test1);
		System.out.println(test2);

		Predicate<Boolean> p2 = (value) -> {
			System.out.println("Predicate Boolean");
			return value;
		};
		boolean test3 = p2.test(true);
		System.out.println(test3);
		boolean test4 = p2.test(false);
		System.out.println(test4);

		Predicate<String> p3 = (str) -> str.length() == 5;
		boolean test5 = p3.test("Manoj");
		System.out.println(test5);

		Predicate<Character> p4 = (ch) -> ch == 'M';
		boolean test6 = p4.test('V');
		System.out.println(test6);

	}

}

package com.nit.exceptionhandling;

/*
 * if we try to convert string into integer but the string is not in a numeric format
 * then we will get a NumberFormatException.
 */
public class NumberFormatExceptionExample {

	public static void main(String[] args) {

		String str = "World";
		int num = Integer.valueOf(str);
		System.out.println(num);
	}

}

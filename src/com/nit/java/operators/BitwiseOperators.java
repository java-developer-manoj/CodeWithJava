package com.nit.java.operators;

public class BitwiseOperators {

	public static void main(String[] args) {
		/*
		 * OR Operator (|)
		 * 
		 * firstly convert two numbers to binary form then compare two binary forms in
		 * comparison if any one is true it will give true(1) lastly add the numbers
		 * with base 2
		 * 
		 */
		int a = 10;
		int b = 20;
		System.out.println(a | b);

		/*
		 * And Operator (&)
		 * 
		 * firstly convert two numbers to binary form then compare two binary forms if
		 * two is true it will give true(1) otherwise it will false(0) lastly add the
		 * numbers with base 2
		 * 
		 */

		System.out.println(a & b);

		/*
		 * XOR Operator (^)
		 * 
		 * firstly convert two numbers to binary form then compare two binary forms if
		 * two is same it will give false(0) otherwise it will true(1) lastly add the
		 * numbers with base 2
		 * 
		 */
		System.out.println(a ^ b);

		/*
		 * Complement Operator (~)
		 * 
		 * direct step: ------------ int num=10; formula -(num)+1;
		 * 
		 * int num=-(num+1); syso(num);// -11
		 * 
		 */

		System.out.println(~14+"...");

		int x = 10;
		System.out.println("Right Shift :" + (x >> 2));
		System.out.println("Left Shift :" + (x << 2));

		System.out.println(~ -8);
	}

}

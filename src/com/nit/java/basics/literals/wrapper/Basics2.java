package com.nit.java.basics.literals.wrapper;

public class Basics2 {
	public static void main(String[] args) {

		int a = 10;
		int b = 20;
		int addition = a + b;
		System.out.println("Addition is :" + addition+false);
		// without third variable
		System.out.println("Addition is :" + (a + b));

		// swap two numbers without third variable
		a = a + b;
		b = a - b;
		a = a - b;
		System.out.println(a);
		System.out.println(b);

	}

}

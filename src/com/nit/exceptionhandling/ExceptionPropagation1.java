package com.nit.exceptionhandling;

public class ExceptionPropagation1 {

	public static void main(String[] args) {

		System.out.println("Main method started!!");
		try {
			m1();
		} catch (ArithmeticException e) {
			System.out.println("Don't divide by Zero!");
		}
		System.out.println("Main method ended!!");

	}

	public static void m1() {

		System.out.println("M1 method start!!");
		m2();
		System.out.println("M1 method end!!");
	}

	public static void m2() {
		System.out.println("M2 method start!!");
		int num = 10 / 0;
		System.out.println("M2 method end!!");
	}

}

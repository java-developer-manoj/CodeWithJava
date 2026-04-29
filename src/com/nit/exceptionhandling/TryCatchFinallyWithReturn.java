package com.nit.exceptionhandling;

public class TryCatchFinallyWithReturn {

	public static void main(String[] args) {
		System.out.println("Main method started");
		System.out.println(m1());
		System.out.println("Main method ended");

	}

	@SuppressWarnings("finally")
	public static int m1() {
		try {
			System.out.println("try block");
			return 10;
		} catch (Exception e) {
			System.out.println("catch block");
			return 20;
		} finally {
			System.out.println("finally block");
			return 100;
		}
		/* System.out.println("hello"); Unreachable code */
	}

}

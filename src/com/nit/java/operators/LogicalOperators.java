package com.nit.java.operators;

public class LogicalOperators {
	public static void main(String[] args) {

		int a = 10;
		int b = 20;
		int c = 20;
		if (a < b && b == c) {
			System.out.println("AND");
		} else {
			System.out.println("Fail");

		}
		if (a < b || b >c) {
			System.out.println("OR");
		} else {
			System.out.println("Fail");

		}
		
		System.out.println(!(a<b));
	}

}

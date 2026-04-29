package com.nit.exceptionhandling;

public class VariableInitializationInTryAndCatch {

	public static void main(String[] args) {

		int x;
		try {
			x = 30;
		} catch (Exception e) {
			x = 100;
			System.out.println(x);
		}
		System.out.println(x);

	}

}

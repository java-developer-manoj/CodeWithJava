package com.nit.exceptionhandling;

public class TryWithFinally1 {

	public static void main(String[] args) {

		System.out.println("Main method started!!");

		try {
			int div = 10 / 0;

		} finally {
			System.out.println("Finally Block");
		}
		System.out.println("Main method ended!!");
	}

}

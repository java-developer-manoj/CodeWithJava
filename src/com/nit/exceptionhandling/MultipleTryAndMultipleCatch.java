package com.nit.exceptionhandling;

import java.util.Scanner;

public class MultipleTryAndMultipleCatch {


	public static void main(String[] args) {

		try {

			System.out.println("Main method started!!!");
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter Number1 : ");
			int num1 = sc.nextInt();
			System.out.println("Enter Number1 : ");
			int num2 = sc.nextInt();

			int div = num1 / num2;
			System.out.println("Remainer of : " + num1 + " and " + num2 + " is :" + div);

		} catch (ArithmeticException e) {

			System.err.println(e.getMessage());

		}

		try {
			int arr[] = { 1, 2, 3, 4, 5 };
			System.out.println(arr[3]);
		} catch (ArrayIndexOutOfBoundsException e) {

			System.err.println(e.getLocalizedMessage());
		}

		try {

			String str = null;
			int length = str.length();
			System.out.println(length);

		} catch (NullPointerException e) {
			System.err.println(e.getMessage());
		}

		System.out.println("Main method ended!!");
	}

}

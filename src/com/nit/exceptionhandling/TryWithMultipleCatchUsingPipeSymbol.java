package com.nit.exceptionhandling;

import java.util.Scanner;

public class TryWithMultipleCatchUsingPipeSymbol {

	public static void main(String[] args) {

		System.out.println("Main method started!!");
		Scanner sc = new Scanner(System.in);
		try(sc) {


			System.out.println("Enter Number1 : ");
			int num1 = sc.nextInt();
			System.out.println("Enter Number1 : ");
			int num2 = sc.nextInt();

			int div = num1 / num2;
			System.out.println("Remainer of : " + num1 + " and " + num2 + " is :" + div);

			int arr[] = { 1, 2, 3, 4, 5 };
			System.out.println(arr[3]);

			String str = "Hello";
			int num = Integer.parseInt(str);
			System.out.println(num);
		} catch ( ArithmeticException  | NumberFormatException  e) {

			System.err.println(e.getMessage());

		}

		System.out.println("Main method ended");
	}

}

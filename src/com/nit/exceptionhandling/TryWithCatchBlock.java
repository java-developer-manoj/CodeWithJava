package com.nit.exceptionhandling;

import java.util.Scanner;

public class TryWithCatchBlock {

	public static void main(String[] args) {

		System.out.println("Hello client!!Welcome to my Application...");
		try {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter Number1 : ");
			int num1 = sc.nextInt();
			System.out.println("Enter Number2 : ");
			int num2 = sc.nextInt();
			int div = num1 / num2;
			System.out.println("Remainer of : " + num1 + " and " + num2 + " is :" + div);
		} catch (Exception e) {
			System.err.println("Divide by Zero Exception");
		}
		System.out.println("Thank you!");
	}

}

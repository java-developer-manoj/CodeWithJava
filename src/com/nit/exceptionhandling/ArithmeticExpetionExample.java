package com.nit.exceptionhandling;

import java.util.Scanner;

/*
 * whenever we try to divide any number by zero then we will get a 
 * ArithmeticException
 */
public class ArithmeticExpetionExample {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number1 : ");
		int num1 = sc.nextInt();
		System.out.println("Enter Number2 : ");
		int num2 = sc.nextInt();

		int div = num1 / num2;
		System.out.println("Remainer of : " + num1 + " and " + num2 + " is :" + div);

	}

}

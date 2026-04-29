package com.nit.exceptionhandling;

import java.util.Scanner;

/*
 * If we take the input,but the not in proper format then we will
 * get a InputMisMatchException
 */
public class InputMismatchExcetionExample {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number :");
		int num = sc.nextInt();//ten
		System.out.println(num);

	}

}

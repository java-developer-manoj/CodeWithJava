package com.nit.logics;

import java.util.Scanner;

/*/
  Strong Number
  -------------
 Each num Factorial Sum is equal to given number
 
145


*/
public class Integer_StrongNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number :");
		int num = sc.nextInt();
		int reminder = 0;
		int temp = num;
		int sum = 0;
		while (num != 0) {
			reminder = num % 10;
			int fact = fact(reminder);
			sum += fact;
			num = num / 10;
		}
		if (temp == sum)
			System.out.println("Strong Number!!");
		else
			System.out.println("Not a Strong Number!!");
	}

	private static int fact(int reminder) {
		int fact = 1;
		for (int i = reminder; i >= 1; i--) {
			fact = fact * i;
		}
		return fact;
	}

}

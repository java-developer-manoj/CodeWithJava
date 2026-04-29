package com.nit.logics;

import java.util.Scanner;

public class Integer_ArmStrongNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number :");
		int num = sc.nextInt();
		String str = String.valueOf(num);
		int length = str.length();
		int temp = num;
		int r = 0;
		int sum = 0;
		while (num != 0) {
			r = num % 10;
			double pow = pow(r, length);
			sum += pow;
			num = num / 10;
		}
		if (sum == temp) {
			System.out.println("ArmStrong number!!");
		} else {
			System.out.println("Not a ArmStrong number!!");

		}

	}

	private static double pow(int r, int length) {
		return Math.pow(r, length);
	}

}

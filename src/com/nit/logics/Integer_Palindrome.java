package com.nit.logics;

public class Integer_Palindrome {

	public static void main(String[] args) {
		int num = 12121;
		int temp = num;
		int reminder = 0;
		int rev = 0;
		while (num != 0) {
			reminder = num % 10;
			rev = (rev * 10) + reminder;
			num = num / 10;
		}
		if (rev == temp)

			System.out.println("Palindrome Number!!");
		else
			System.out.println("Not a Palindrome Number!!");

	}

}

package com.nit.logics;

public class Integer_Reverse {

	public static void main(String[] args) {

		int num = 121;
		int reminder ;
		int rev = 0;
		while (num != 0) {
			reminder = num % 10;
			rev = (rev*10)+reminder;
			num = num / 10;
		}
		System.out.println(rev);
	}

}

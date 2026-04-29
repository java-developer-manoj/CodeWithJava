package com.nit.logics;

public class Integer_NeoneNumber {

	public static void main(String[] args) {

		
		//squre of number sum equal to number
		int number = 9;

		int num = number * number;
		int sum = 0;
		int reminder = 0;
		while (num != 0) {
			reminder = num % 10;
			sum += reminder;
			num = num / 10;
		}
		
		if (sum == number)
			System.out.println("Neone Number!!");
		else
			System.out.println("Not a Neone Number!!");
	}

}

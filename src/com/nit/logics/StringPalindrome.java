package com.nit.logics;

public class StringPalindrome {

	public static void main(String[] args) {

		String str = "MOM";

		char[] arr = str.toCharArray();

		String s ="";
		
		for (int i = arr.length - 1; i >= 0; i--) {
			s += arr[i];
		}
		if (str.equals(s)) {
			System.out.println("Palindrome!!");
		} else {
			System.out.println("Not a Palindrome!");
		}
	}

}

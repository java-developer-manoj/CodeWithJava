package com.nit.logics;

import java.util.Arrays;

public class String_Anagram {

	public static void main(String[] args) {

		String str1 = "RACE";
		String str2 = "CARE";

		char[] arr1 =str1.toCharArray();
		char[] arr2 =str2.toCharArray();
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		
		boolean result = Arrays.equals(arr1, arr2);
		if (result)
			System.out.println("Two strings are anagram");
		else
			System.out.println("Two strings are not anagram");

	}

}

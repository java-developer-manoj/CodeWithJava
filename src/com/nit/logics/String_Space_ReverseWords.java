package com.nit.logics;

public class String_Space_ReverseWords {

	public static void main(String[] args) {

		String name = "Iam Manoj Kumar Mengani";
		String[] split =name.split(" ");
		for (int i = split.length - 1; i >= 0; i--) {

			System.out.print(split[i]+" ");
		}
	}

}

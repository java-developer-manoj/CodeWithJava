package com.nit.logics;

public class String_SpaceAfterReverseWord {

	public static void main(String[] args) {
		String name = "Iam Manoj Kumar Mengani";
		String rev = "";
		String[] split = name.split(" ");

		for (int i = 0;i < split.length; i++) {
			for (int k = split[i].length() - 1; k >= 0; k--) {
				rev+=split[i].charAt(k);
			}
			rev += " ";
		}
		System.out.println(rev);
	}

}

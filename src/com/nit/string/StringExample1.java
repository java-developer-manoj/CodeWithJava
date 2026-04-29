package com.nit.string;

public class StringExample1 {

	public static void main(String[] args) {

		String str = "HYDERABAD";
		str.toLowerCase();
		System.out.println(str);// HYDERABAD
		str.toLowerCase();
		System.out.println(str);// HYDERABAD
		String lowerCase = str.toLowerCase();
		System.out.println(lowerCase);// hyderabad

		final String substring = str.substring(2);
		System.out.println(substring);
	}

}

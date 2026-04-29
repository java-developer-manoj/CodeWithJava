package com.nit.methodchaining;

public class MethodChaining1 {

	public static void main(String[] args) {

		String fav="My fav ";
		String concat = fav.concat("Hero is Prabhas");
		
		System.out.println(concat);
		
		
		String str="Iam ";
		int length = str.concat("working in deloite company").toUpperCase().length();
		
		System.out.println(length);
	}

}

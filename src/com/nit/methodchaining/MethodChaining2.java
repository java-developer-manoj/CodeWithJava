package com.nit.methodchaining;


public class MethodChaining2 {

	public static void main(String[] args) {

		String str="India ";
		char charAt = str.toUpperCase().concat("IS MY FAVOURITE COUNTRY").charAt(10);
		System.out.println(charAt);
		
	}

}

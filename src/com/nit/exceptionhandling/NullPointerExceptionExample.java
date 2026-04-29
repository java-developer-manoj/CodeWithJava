package com.nit.exceptionhandling;

/*
 * If we try to call a non-static method on null then we will get a 
 * NullPointerException.
 */
public class NullPointerExceptionExample {


	public static void main(String[] args) {

		String s = null;
		s.concat("Hello");
		System.out.println(s);

	}

}

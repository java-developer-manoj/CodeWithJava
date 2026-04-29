package com.nit.wrapperclasse;

public class Unboxing_1 {

	public static void main(String[] args) {
		Integer a = 10;
		int b1=10;
		System.out.println(a==b1);
		int b = a.intValue();
		System.out.println(a);// 10
		System.out.println(b);// 10
		System.out.println(a == b);// true
		System.out.println(a.equals(b));// true
		
		
	}

}

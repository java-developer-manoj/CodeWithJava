package com.nit.string;

public class StringGC {

	public static void main(String[] args) {

		String s1 = "Mumbai";
		System.out.println(s1.hashCode());
		s1 = null;
		System.gc();
		String s2 = "Mumbai";
		System.out.println(s2.hashCode());

		
	}

}

package com.nit.string;

public class StringComparision {

	public static void main(String[] args) {

		String str1 = new String("Hyd");
		String str2 = "Hyd";
		System.out.println(str1.equals(str2));// true
		System.out.println(str1 == str2);// false
		System.out.println(str1.hashCode());// 56789
		System.out.println(str2.hashCode());// 56789

		String s1 = "India";
		String s2 = "India";

		System.out.println(s1.equals(s2));// true
		System.out.println(s1 == s2);// true
		System.out.println(s1.hashCode());// 9876
		System.out.println(s2.hashCode());// 9876

		String s3 = "Mncl";
		String s4 = new String("Mncl");

		System.out.println(s3.equals(s4));// true
		System.out.println(s3 == s4);// false
		System.out.println(s3.hashCode());// 45666112
		System.out.println(s4.hashCode());// 45666112

		String s5 = new String("Blpt");
		String s6 = new String("Blpt");
		System.out.println(s5.equals(s6));// true
		System.out.println(s5 == s6);// false
		System.out.println(s5.hashCode());// 45666112
		System.out.println(s6.hashCode());// 45666112
	}

}

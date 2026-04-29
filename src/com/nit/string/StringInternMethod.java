package com.nit.string;

public class StringInternMethod {

	public static void main(String[] args) {
		String str1 = new String("Hyd");
		String str2 = "Hyd";
		System.out.println(str1.equals(str2));// true
		System.out.println(str1.hashCode() == str2.hashCode());// true
		System.out.println(str1 == str2);// false
		str1 = str1.intern();
		System.out.println(str1 == str2);// true
	}

}

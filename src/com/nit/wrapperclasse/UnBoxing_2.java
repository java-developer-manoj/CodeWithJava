package com.nit.wrapperclasse;

public class UnBoxing_2 {

	public static void main(String[] args) {
		Double d = 123.0;
		double num = d.doubleValue();
		System.out.println(num);

		Character ch = 'a';
		 char ch1 = ch.charValue();
		System.out.println(ch1);

		Float f = 123f;
		float f1 = f.floatValue();
		System.out.println(f1);

		Boolean b = true;
		boolean b1 = b.booleanValue();
		System.out.println(b1);
	}

}

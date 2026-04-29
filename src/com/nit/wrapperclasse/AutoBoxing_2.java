package com.nit.wrapperclasse;

public class AutoBoxing_2 {

	public static void main(String[] args) {

		double d = 123.0;
		Double num = Double.valueOf(d);
		System.out.println(num);

		char ch = 'a';
		Character ch1 = Character.valueOf(ch);
		System.out.println(ch1);

		float f = 123f;
		Float f1 = Float.valueOf(f);
		System.out.println(f1);

		boolean b = true;
		Boolean b1 = Boolean.valueOf(b);
		System.out.println(b1);
	}

}

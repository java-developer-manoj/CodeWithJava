package com.nit.java.basics.literals.wrapper;

public class WrapperClasses {
	public static void main(String[] args) {

		char c = 'A'+1;
		System.out.println(c + 1);
		System.out.println('A'+'B');

		Integer a = 10;
		int b = a;

		System.out.println(b);
		System.out.println(a == b);

		int a1 = 20;
		Integer b1 = a1;
		System.out.println(b1);

		Float F = 10f;
		float f = F;
		System.out.println(f);

		float f1 = 40;
		Float F1 = f1;
		System.out.println(F1);

	}
}

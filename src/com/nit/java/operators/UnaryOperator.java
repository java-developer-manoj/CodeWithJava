package com.nit.java.operators;

public class UnaryOperator {

	static int x = 10;

	public static void main(String[] args) {

		int x1 = x++;
		int y = --x;
		System.out.println(y);

		double d = 20.678;
		double d1 = ++d;

		System.out.println(d1);

		float f = 10;
		float f1 = ++f;
		System.out.println(f1);

		int a = 10;
		int b = --a;
		System.out.println(b);

		int c = 11;
		System.out.println(c++);

		boolean s = true;
		boolean s1 = !(s);
		System.out.println(s1);

		int x = 15;
		/* int q = --(++x);error */
		int q = -(++x);
		System.out.println(q);

		double ddd=121.21;
		++ddd;
		System.out.println(ddd);

		char ch ='A';
		ch++;
		System.out.println(ch);
	}
}

package com.nit.java8features.lambdaexpression;

@FunctionalInterface
interface School {
	void m1();
}

@FunctionalInterface
interface College {
	void m1(int a, int b);
}
@FunctionalInterface
interface Department {
	int m1();
}
@FunctionalInterface
interface Company {

	int m1(int a, int b);

}

public class LambdaExpressionWithAllTypes {

	public static void main(String[] args) {

		School s = () -> System.out.println("Please come to the class regulary");
		s.m1();
		College c = (m, n) -> System.out.println("College fee of Manoj and Venky" + (m + n));
		c.m1(10000, 5000);
		Department d = () -> 10;
		int m1 = d.m1();
		System.out.println(m1);
		Company com = (a, b) -> a * b;
		int m2 = com.m1(23, 21);
		System.out.println(m2);
	}

}

package com.nit.java.operators;

public class ArithmeticOperators {

	public static void main(String[] args) {

		int a = 10;
		int b = 20;

		int sum = a + b;
		int sub = a - b;
		int mul = a * b;
		int div = a / b;// if dividend is smaller than divisor the out put will be zero
		int mod = a % b;// if dividend is smaller than divisor the out put will be dividend
		System.out.println(sum);
		System.out.println(sub);
		System.out.println(sum);
		System.out.println(mul);
		System.out.println(div);
		System.out.println(mod);

		// BODMAS THEORY
		System.out.println(a + b + a - b + a * b + a / b + a % b);
	}

}

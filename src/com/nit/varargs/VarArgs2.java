package com.nit.varargs;

public class VarArgs2 {

	public static void m1(Object... x) {
		for (Object value : x) {
			System.out.println(value);
		}
	}

	public static void main(String[] args) {
		VarArgs2.m1(10.0f);
		VarArgs2.m1(10, 299.0f, 499.d);
		VarArgs2.m1("Hello", 789, 'A', 789.d);
	}

}

package com.nit.varargs;

public class VarArgs1 {

	public static void m1(int x, int... y) {
		System.out.println(x);
		for (int value : y) {
			System.out.println(value);
		}
	}

	public static void main(String[] args) {
		VarArgs1.m1(10);
		VarArgs1.m1(10, 299, 499);
		VarArgs1.m1(26, 789, 789, 789);
	}

}

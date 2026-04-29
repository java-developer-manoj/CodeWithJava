package com.nit.polymorphism;

public class MethodOverLoading_1 {

	public void m1() {
		System.out.println("M1 0-parameter");
	}

	public int m1(int num) {
		return num;
	}

	public void m1(int num1, int num2) {
		System.out.println(num1 + " " + num2);
	}

	public static void main(String[] args) {

		MethodOverLoading_1 mol = new MethodOverLoading_1();
		mol.m1();
		int m1 = mol.m1(10);
		System.out.println(m1);
		mol.m1(25, 75);

	}

}

package com.nit.polymorphism;

class K {

	public void m1(int... a) {
		System.out.println("int");
	}

	public void m1(boolean... b) {
		System.out.println("boolean");
	}

}

public class MethodOverLoading_12 {

	public static void main(String[] args) {

		K a = new K();
		/* a.m1(); Ambiguity Issue */

	}

}

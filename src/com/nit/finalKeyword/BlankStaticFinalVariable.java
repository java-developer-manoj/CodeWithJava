package com.nit.finalKeyword;

public class BlankStaticFinalVariable {

	static final int x;
	static {
		m1();
		x = 100;
	}

	public static void m1() {
		System.out.println(x);
	}

	public static void main(String[] args) {
		System.out.println("main method");
		System.out.println(BlankStaticFinalVariable.x);
	}

}

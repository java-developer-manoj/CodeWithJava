package com.nit.abstraction;

interface A {

	int x=100;
	default void m1(){
		System.out.println("df");
	};
}

interface B {
	int x=200;
	default void m1(){
		System.out.println("df");
	};
}

class C  implements A ,B{

	@Override
	public void m1() {

		System.out.println(A.x);
		A.super.m1();

	}
}

public class MultipleInheritanceUsingInterface {

	public static void main(String[] args) {

		C c = new C();
		c.m1();
	//	System.out.println(c.x);
	}

}

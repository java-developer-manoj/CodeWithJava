package com.nit.abstraction;

interface Demo {
	void m1();
}

interface Test extends Demo {
	void m2();
}

class Show implements Test {

	@Override
	public void m1() {
		System.out.println("m1 method of show class");
	}

	@Override
	public void m2() {
		System.out.println("m2 method of show class");

	}

}

public class InterfaceExtendsAnotherInterface {

	public static void main(String[] args) {

		Test t = new Show();
		t.m1();
		t.m2();
		Demo d = new Show();
		d.m1();
		/*
		 * d.m2(); it throws compilation error because m2 method is not available in
		 * Demo class
		 */

	}

}

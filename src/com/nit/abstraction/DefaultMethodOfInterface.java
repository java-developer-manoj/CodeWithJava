package com.nit.abstraction;

interface M {

	void m1();

	default void m2() {
		System.out.println("Default method of M interface ");
	}

}

class N implements M {

	@Override
	public void m1() {
		System.out.println("m1 method of N class");
	}

	public void m3()
	{
		System.out.println("m3 method of N class");
	}

}

class P implements M {

	@Override
	public void m1() {

		System.out.println("m1 method of P class");
	}

	@Override
	public void m2() {
		System.out.println("default method m2 overriden in P class");

	}
}

public  class DefaultMethodOfInterface {

	public static void main(String[] args) {

		M m = new N();
		m.m1();
		m.m2();
//		m.m3();Not possible because it's N class method
		System.out.println("---------------------");
		M m1 = new P();
		m1.m1();
		m1.m2();


	}



}

package com.nit.inheritance;

class Alphaaa {

	public void foo(Long args) {
		System.out.print("Alpha : foo");
	}

	public void bar(String a) {
		System.out.print("Alpha : bar");
	}
}

class Betaaa extends Alphaaa {


	public void foo(String a) {
		System.out.print("Beta : foo");
	}

	@Override
	public void bar(String a) {
		System.out.print("Beta : bar");
	}

	public static void main(String[] argv) {

		Alphaaa a = new Betaaa();
		Betaaa b = (Betaaa) a;

//		a.fool("test");
//		b.fool("test");
//
//		a.bar("test");
//		b.bar("test");
	}
}

public class Testaa {

	public static void main(String[] args) {

	}
}
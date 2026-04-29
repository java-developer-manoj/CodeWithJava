package com.nit.abstraction;

interface Robo {

	default void m1() {

		System.out.println("default  void m1()");
		m2();
		m3();
		m4();
	}

	 static void m2() {
		System.out.println("Public static void m2 ()");
		/* m4(); error */
		m3();
		/* m1(); Error */
	}

	private static void m3() {
		System.out.println("private static void m3 ()");
		/* m1(); Error */
		m2();
		/* m4(); Error */

	}

	private void m4() {
		System.out.println("private static void m4 ()");

		m1();
		m2();
		m3();
	}

}


class Sky implements Robo
{
	
}
public class InterfaceWithAllThePossibleMethods {

	public static void main(String[] args) {

		Sky s=new Sky();
		s.m1();
		
	}

}

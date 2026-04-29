package com.nit.abstraction;

interface T {

	private static void staticMethod() {
		System.out.println(" Static method!!");
	}

	default void defaultMethod() {
		staticMethod();
		System.out.println("Default method!!");
	}
}

class Y implements T {
	

}

public class PrivateStaticMethodOfInterface {

	public static void main(String[] args) {

		Y y = new Y();
		y.defaultMethod();
	}

}

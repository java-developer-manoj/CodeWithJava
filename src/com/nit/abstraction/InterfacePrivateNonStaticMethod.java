package com.nit.abstraction;

interface L {

	private void nonStaticMethod() {
		System.out.println("Non Static method!!");
	}

	default void defaultMethod() {
		nonStaticMethod();
		System.out.println("Default method!!");
	}
}

class J implements L {

}

public class InterfacePrivateNonStaticMethod {

	public static void main(String[] args) {

	J j=new J();
	j.defaultMethod();
	}

}

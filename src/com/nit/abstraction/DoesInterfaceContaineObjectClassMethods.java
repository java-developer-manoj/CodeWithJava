package com.nit.abstraction;

interface Human {

	void eat();

}

class Men implements Human {

	@Override
	public void eat() {
		System.out.println("Man Eat");
	}

}

class Women implements Human {

	@Override
	public void eat() {
		System.out.println("Women Eat");
	}

}

public class DoesInterfaceContaineObjectClassMethods {

	public static void main(String[] args) {

		Human h1 = new Men();
		Human h2 = new Women();
		System.out.println(h1.equals(h2));
		System.out.println(h1.hashCode() == h2.hashCode());
	}

}

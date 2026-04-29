package com.nit.polymorphism;

class Demo {

	public Demo() {
		this(200);
		System.out.println("No Argument Constructor!!");
	}

	public Demo(int x) {

		this(200, 300);
		System.out.println("One Argument Constructor :" + x);

	}

	public Demo(int x, int y) {
		System.out.println("Two Argument Constructor :" + x + ", " + y);
	}

}

public class ConstructorChaining {

	public static void main(String[] args) {
		Demo d = new Demo();

	}

}

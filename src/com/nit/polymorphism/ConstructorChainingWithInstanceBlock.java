package com.nit.polymorphism;

class Uff {

	public Uff() {
		this(200);
		System.out.println("No Argument Constructor!!");
	}

	public Uff(int x) {

		System.out.println("One Argument Constructor :" + x);

	}

	public Uff(int x, int y) {
		this();
		System.out.println("Two Argument Constructor :" + x + ", " + y);
	}

	{
		System.out.println("Non-Static Block!!");
	}

}

public class ConstructorChainingWithInstanceBlock {

	public static void main(String[] args) {
		
		
		Uff u=new Uff(1,2);

	}

}

package com.nit.polymorphism;

class Bird {
	
	public Object fly() {
		System.out.println("Bird Fly");
		return null;
	}

}

class Peacock extends Bird {
	@Override
	public String fly() {
		System.out.println("peacock Fly");
		return null;
	}
}

public class CoVariant_1 {

	public static void main(String[] args) {

		Bird b = new Bird();
		b.fly();
		Bird b1 = new Peacock();
		b1.fly();

	}

}

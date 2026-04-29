package com.nit.polymorphism;

class Animal {
	public void roam() {
		System.out.println("Generic Roaming!!!");
	}
}

class Lion extends Animal {
	public void roam() {
		System.out.println("Lion Roaming!!!");
	}

}

public class MethodOverRiding_1 {

	public static void main(String[] args) {

		Animal a = new Animal();
		a.roam();// Generic Roaming

		Lion l = new Lion();
		l.roam();// Lion Roaming

		Animal aa = new Lion();
		aa.roam();// Lion Roaming

	}

}

package com.nit.anonymousinnerclass;

interface Animal {
	void roam();
}

public class AnonymousInnerClass3 {

	public static void main(String[] args) {

		Animal lion = new Animal() {
			@Override
			public void roam() {

			}
		};
		lion.roam();
		
		Animal Dog = () -> System.out.println("Dog is roaming!!");
		Dog.roam();
	}

}

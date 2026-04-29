package com.nit.anonymousinnerclass;

@FunctionalInterface
 interface  Parent {
	void m1();
}

public class AnonymousInnerClass2 {

	public static void main(String[] args) {

		Parent child = () -> System.out.println("Hloo");
		child.m1();
	}

}

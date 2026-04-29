package com.nit.inheritance;

class Parent {

	public Parent(int num) {
		System.out.println(num);
	}

	public Parent(String str, int num) {

		this(num);
		System.out.println(str);
	}

}

public class Child extends Parent {

	public Child(String str, int num) {
		super(str, num);
		System.out.println("T." + str + " " + num);
	}

	public static void main(String[] args) {

		Child ch = new Child("Vamshi", 789);

	}

}

package com.nit.oops;

public class Department {

	public Department() {
		System.out.println("constructor");
	}

	public void m1() {
		System.out.println("m1 mehtod()");
	}

	public static void main(String[] args) {
		new Department().m1();
	}

}

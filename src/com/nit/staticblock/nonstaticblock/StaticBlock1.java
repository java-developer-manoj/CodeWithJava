package com.nit.staticblock.nonstaticblock;

class Foo {

	Foo() {
		System.out.println("constructor!!");
	}

	static {
		System.out.println("static block");
	}

	{
		System.out.println("Non static block");
	}
}

public class StaticBlock1 {

	public static void main(String[] args) {

		System.out.println("Main method!");
		
		//output :Main method only because we are not loading Foo class
	}

}

package com.nit.staticblock.nonstaticblock;

class A {
	static {
		System.out.println("A");
	}

	{
		System.out.println("B");
	}

	A() {
		System.out.println("C");
	}
}

class B extends A {
	static {
		System.out.println("D");
	}

	{
		System.out.println("E");
	}

	B() {
		System.out.println("F");
	}

}

public class StaticAndNonStaticBlocks {
	public static void main(String[] args) {
		new B();
	}
}

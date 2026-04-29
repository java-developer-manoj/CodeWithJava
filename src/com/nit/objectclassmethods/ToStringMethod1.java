package com.nit.objectclassmethods;

class Foo {

	@Override
	public String toString() {
		String name = super.toString();
		return "NIT" + name;
	}

}

public class ToStringMethod1 {

	public static void main(String[] args) {

		Foo f = new Foo();
		System.out.println(f);

		Object o = new Foo();
		System.out.println(o);

	}

}

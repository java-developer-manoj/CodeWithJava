package com.nit.inheritance;

class Demo {

	Demo() {
		System.out.println("Demo");
	}

}

public class SuperKeyword_SuperOf extends Demo {
	SuperKeyword_SuperOf() {
		super();
		System.out.println("SuperKeyword_SuperOf");
	}

	public static void main(String[] args) {

		SuperKeyword_SuperOf ss = new SuperKeyword_SuperOf();

	}
}

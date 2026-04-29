package com.nit.inheritance;

class Zoo {

	protected static int x = 100;

	public static String Animal() {
		return "Animal";
	}

}

class Park extends Zoo {

	public static String Animal() {
		return "Animal";
	}
}

public class StaticVariablesAndStaticMethodsOfSuperClass {

	public static void main(String[] args) {
		Park park = new Park();
		System.out.println("Super class static variable :" + park.x);
		System.out.println("Super class static Method :" + park.Animal());
	}

}

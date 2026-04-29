package com.nit.instanceoperator;

/*
 * It is an operator as well as keyword.
 * 
 * it returns always true or false.
 * 
 * it is mainly used to verify whether a reference
 * variable referring to that particular object or not.
 */
public class InstanceOperator {

	public static void main(String[] args) {

		String name = "Manoj";
		if (name instanceof String) {
			System.out.println("String");
		}

		if (name instanceof Object) {
			System.out.println("String");
		}

		String s = new String("Hello");
		if (s instanceof String) {
			System.out.println("String");
		}

		Integer i = 10;

		if (i instanceof Integer) {
			System.out.println("Integer");
		}
		if (i instanceof Object) {
			System.out.println("Integer");
		}

	}

}

package com.nit.statica.nonstatic;

public class StaticVarible {
	static int num = 10;

	public static void main(String[] args) {

		modify(num);
		System.out.println(num);//10 
		/*
		 * because it will modify parameter variable if we want modify we change the
		 * parameter variable name.we can't use this key word because its static context.
		 */
	}

	private static void modify(int num) {
		num = num + 10;

	}
}

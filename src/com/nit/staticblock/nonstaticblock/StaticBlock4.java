package com.nit.staticblock.nonstaticblock;


class Wild {
	static {
		i = 100; // Initialization is possible
		m1();
		System.out.println(Wild.i); // valid
	}

	public static void m1(){
		System.out.println(i);
	}
	static int i;


}

public class StaticBlock4 {

	public static void main(String[] args) {
		System.out.println(Wild.i);
	}
}
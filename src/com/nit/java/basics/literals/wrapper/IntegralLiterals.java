package com.nit.java.basics.literals.wrapper;

public class IntegralLiterals {
	public static void main(String[] args) {

		// Octal Literals
		int one = 01;
		int six = 06;
		int seven = 07;
		int eight = 010;
		int nine = 011;
		System.out.println("Octal 01 = " + one);
		System.out.println("Octal 06 = " + six);
		System.out.println("Octal 07 = " + seven);
		System.out.println("Octal 010 = " + eight);
		System.out.println("Octal 011   = " + nine);

		// Hexadecimal Literals

		int i = 0x10; // 16
		int j = 0Xadd; // 2781
		System.out.println(i);
		System.out.println(j);
		// Binary Literals
		int s = 0b101;
		int t = 0B111;
		System.out.println(s); // 5
		System.out.println(t); // 7

	}

}

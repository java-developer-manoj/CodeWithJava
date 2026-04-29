package com.nit.java.basics.literals.wrapper;

public class Converting_Decimal_To_Another_NumberSystem {

	public static void main(String[] args) {

		int a = 10;
		int b = 20;
		int c = 30;
		String binaryString = Integer.toBinaryString(a);
		String octalString = Integer.toOctalString(b);
		String hexString = Integer.toHexString(c);
		System.out.println(binaryString);
		System.out.println(octalString);
		System.out.println(hexString);

	}

}

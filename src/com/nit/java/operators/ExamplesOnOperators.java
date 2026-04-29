package com.nit.java.operators;

public class ExamplesOnOperators {
	public static void main(String[] args) {

		short s = 10;
		short s1 = 20;
		/* short s2=(s+s1); Error */
		short s2 = (short) (s + s1);
		System.out.println(s2);

		short s3 = 10;
		/* short s5=-s3; Error */
		short s4 = (short) -s3;
		System.out.println(s4);

		short y = 2;
		short t = 1;
		y += t; // y = y + t [Short hand operator]
		System.out.println(s);

		byte b = 10;
		byte b1 = 30;
		/* byte b2=b+b1; Error */

		byte b2 = (byte) (b + b1);
		System.out.println(b2);

		byte b3 = 10;
		/* byte b4=-b3;Error */

		byte b4 = (byte) -b3;
		System.out.println(b4);

	}

}

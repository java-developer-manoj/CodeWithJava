package com.nit.java.operators;

public class BooleanOperators {

	public static void main(String[] args) {

		boolean A = true;
		boolean B = false;

		System.out.println("A|B = " + (A | B));
		System.out.println("A&B = " + (A & B));
		System.out.println("!A = " + (!A));
		System.out.println("A^B = " + (A ^ B));
		System.out.println("(A|B)&A = " + ((A | B) & A));

		int x = 5;

		if (++x > 6 & ++x > 7) // Boolean AND
		{
			x++;
		}
		System.out.println(x);//7

		if (++x > 6 & ++x > 7) // Boolean OR
		{
			x++;
		}
		System.out.println(x);//10

	}

}

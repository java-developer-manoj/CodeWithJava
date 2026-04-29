package com.nit.enumexample;

public class EnumObjectComparing {

	 enum Color {  //private, public, protected, static
		RED, WHITE, BLACK, BLUE, PINK;
	}

	public static void main(String[] args) {
		Color c1 = Color.RED;
		Color c2 = Color.RED;
		if (c1 == c2) {
			System.out.println("Both objects are equal!!");
		} else {
			System.out.println("Both objects are not equal!!");
		}
		
		if(c1.equals(c2))
		{
			System.out.println("content same ");
		}
		else {
			System.out.println("content not same");
		}

	}

}

package com.nit.enumexample;

public class EnumInSwith {

	public static void main(String[] args) {

		Colors color = Colors.RED;

		switch (color) {
		case RED:
			System.out.println("RED");
			break;
		case BLACK:
			System.out.println("BLACK");
			break;

		case BLUE:
			System.out.println("BLUE");
			break;

		case GREEN:
			System.out.println("GREEN");
			break;

		case WHITE:
			System.out.println("WHITE");
			break;
		default:
			System.out.println("None of the above");

		}

	}

}

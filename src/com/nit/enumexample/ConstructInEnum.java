package com.nit.enumexample;

enum Color {

	RED("red"), WHITE("white"), BLACK("black"), BLUE("green");
	 String name;
	 Color(String name) {
		this.name=name;
	}

	public String getName() {
		return name;
	}
}

public class ConstructInEnum {

	public static void main(String[] args) {

		System.out.println(Color.RED);
		System.out.println(Color.BLACK);
		final Color[] values = Color.values();

		for(Color color:values)
		{
			System.out.println(color+" "+color.getName());
		}

	}

}

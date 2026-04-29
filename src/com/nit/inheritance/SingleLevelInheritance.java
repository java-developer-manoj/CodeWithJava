package com.nit.inheritance;

class Shape {
	int x;

	Shape(int x) {
		this.x = x;
	}

	public int getX() {
		return x;

	}

}

class Square extends Shape {

	public  Square(int x) {
		super(x);
	}

	public void areaOfSquare() {
		int num = x * x;
		System.out.println(num);
	}
}

public class SingleLevelInheritance {

	public static void main(String[] args) {

		Square s = new Square(12);
		s.areaOfSquare();
	}
}

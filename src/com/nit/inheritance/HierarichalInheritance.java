package com.nit.inheritance;

class Shape1 {
	int x;

	public Shape1(int x) {
		this.x = x;
		System.out.println("side :" + x);

	}

}

class Square1 extends Shape1 {

	public Square1(int x) {
		super(x);
		
	}

	public void getSquareArea() {
		int area = x * x;
		System.out.println("Square Area :" + area);
	}

}

class Rectangle extends Shape1 {

	protected int breadth;

	public Rectangle(int breadth, int length) {
		super(length);
		this.breadth = breadth;

	}

	public void areaOfRectangle() {
		int area = x * breadth;
		System.out.println("Rectangle Area :"+area);
		
	}

}

public class HierarichalInheritance {

	public static void main(String[] args) {

		Square1 sq = new Square1(10);
		sq.getSquareArea();
		Rectangle rc = new Rectangle(12, 12);
		rc.areaOfRectangle();
	}

}

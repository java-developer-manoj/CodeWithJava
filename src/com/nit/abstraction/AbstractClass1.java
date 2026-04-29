package com.nit.abstraction;

abstract class Shape {

	protected abstract void area();
}

class Rectangle extends Shape {

	@Override
	protected void area() {

		System.out.println("Rectangle Area!!!");

	}

}

class Circle extends Shape {

	@Override
	public void area() {
		System.out.println("Circle Area!!!");
    }


}

public class AbstractClass1 {
	public static void main(String[] args) {


	}

}

































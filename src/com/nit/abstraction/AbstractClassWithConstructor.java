package com.nit.abstraction;

abstract class Car {

	protected int x = 100;//instance variable
	
	public static int y=200;//static variable
	
	{
		System.out.println("instance block");
	}
	static{
		System.out.println("static block");
	}
	
	
	public Car() {
		System.out.println("Car constructor");
	}

	public void details() {
		System.out.println("Car has 4 veels");
	}

	public abstract void run();
}

class Honda extends Car {

	@Override
	public void run() {
		System.out.println("Honda Car runs with speed :" + (x+y));
	}

}

public class AbstractClassWithConstructor {

	public static void main(String[] args) throws ClassNotFoundException {

		Car c = new Honda();
		c.details();
		c.run();
		Class.forName("com.nit.abstraction.Car");//loading class without creating object.

	}

}

package com.nit.polymorphism;

class Vehicle {

	public void ride() {
		System.out.println("Vehicle Is Going!!");
	}

	public void hello() {
		System.out.println("Hello");
	}
}

class Bike extends Vehicle {

	public void ride() {
		System.out.println("Bike Is Going!!");
	}

}

class Car extends Vehicle {

	public void ride() {
		System.out.println("Car Is Going!!");
	}

}

public class MethodOverRidingWithDynamicMethodDispatch {

	public static void main(String[] args) {

		Vehicle v = null;
		v = new Car();
		v.ride();
		v = new Bike();
		v.ride();

	}

}

package com.nit.hasarelation;

class Engine {
	public int manfacture;
	public String engineName;
	public int expiry;

	public Engine(int manfacture, String engineName, int expiry) {
		super();
		this.manfacture = manfacture;
		this.engineName = engineName;
		this.expiry = expiry;
	}

	@Override
	public String toString() {
		return "Engine [manfacture=" + manfacture + ", engineName=" + engineName + ", expiry=" + expiry + "]";
	}

}

class Car {

	public String carName;
	public String carNo;
	public int carSpeed;
	public double carPrice;
	private final Engine engine;

	public Car(String carName, String carNo, int carSpeed, double carPrice) {
		super();
		this.carName = carName;
		this.carNo = carNo;
		this.carSpeed = carSpeed;
		this.carPrice = carPrice;
		this.engine = new Engine(2000, "UI", 3000);

	}

	@Override
	public String toString() {
		return "Car [carName=" + carName + ", carNo=" + carNo + ", carSpeed=" + carSpeed + ", carPrice=" + carPrice
				+ ", engine=" + engine + "]";
	}

}

public class Composition {

	public static void main(String[] args) {

		Car c = new Car("Audi", "TS01-2141", 300, 9000000);
		System.out.println(c);
		c=null;
		/*
		 * It is strong relation between the two classes
		 * Here child object can't exist without parent object
		 */
	}

}

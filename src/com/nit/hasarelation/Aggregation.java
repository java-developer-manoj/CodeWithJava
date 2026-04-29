package com.nit.hasarelation;
/*
it is a weak reference child object can present,if parent null also or removed
 */
class Vehicle {

	public int vehicleNo;
	public String vehicleName;

	public Vehicle(int vehicleNo, String vehicleName) {
		super();
		this.vehicleNo = vehicleNo;
		this.vehicleName = vehicleName;
	}

	@Override
	public String toString() {
		return "Vehicle [vehicleNo=" + vehicleNo + ", vehicleName=" + vehicleName + "]";
	}

}

class Customer {
	public int custId;
	public String custName;
	private final Vehicle vehicle;

	public Customer(int custId, String custName, Vehicle vehicle) {
		super();
		this.custId = custId;
		this.custName = custName;
		this.vehicle = vehicle;
	}

	@Override
	public String toString() {
		return "Customer [custId=" + custId + ", custName=" + custName + ", vehicle=" + vehicle + "]";
	}

}

public class Aggregation {

	public static void main(String[] args) {
		
		Vehicle v=new Vehicle(1, "Bike");
		Customer c=new Customer(12, "Venky", v);
		System.out.println(c);
		c=null;
		/*
		 * It is weak reference between the two classes.
		 * child object can exist without parent object
		 */
		System.out.println(v);

	}

}

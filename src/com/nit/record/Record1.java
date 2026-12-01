package com.nit.record;

record Customer(int custId, String custName, double custBill) {

	public Customer {

		if (custId <= 0) {
			System.out.println("Customers Not available!!");
		}
	}

}

public class Record1 {

	public static void main(String[] args) {

		Customer c1 = new Customer(1, "Nithin", 2000);
		Customer c2 = new Customer(2, "Venkatesh", 3000);
		System.out.println(c1);// to string
		System.out.println(c1.getClass());// get class
		System.out.println(c1.custId());// getter
		System.out.println(c1.custName());// getter
		System.out.println(c1.custBill());// getter
		System.out.println(c1.equals(c2));// equals
		System.out.println(c1.hashCode() == c2.hashCode());// hashcode

	}

}

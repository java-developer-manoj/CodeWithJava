package com.nit.objectclassmethods;

import java.util.Objects;

class Customer1 {

	public int customerId;
	public String customerName;

	public Customer1(int customerId, String customerName) {
		super();
		this.customerId = customerId;
		this.customerName = customerName;
	}

	@Override
	public int hashCode() {
		return Objects.hash(customerId, customerName);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Customer1 other = (Customer1) obj;
		return customerId == other.customerId && Objects.equals(customerName, other.customerName);
	}

}

public class EqualsMethod1 {
	public static void main(String[] args) {

		Customer1 c1 = new Customer1(1, "Manoj");
		Customer1 c2 = new Customer1(1, "Manoj");
		System.out.println(c1 == c2);// false
		System.out.println(c1.equals(c2));// true
		System.out.println(c1.hashCode() == c2.hashCode());// true

	}

}

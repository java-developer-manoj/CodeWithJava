package com.nit.methodreturntype;

public class Customer {
	private int customerId;
	private String customerName;
	private double customerBill;

	public Customer(int customerId, String customerName, double customerBill) {
		super();
		this.customerId = customerId;
		this.customerName = customerName;
		this.customerBill = customerBill;
	}

	public static Customer getCustomerObject() {
		return new Customer(1, "Venkatesh", 2000.0);
	}

	@Override
	public String toString() {
		return "Customer [customerId=" + customerId + ", customerName=" + customerName + ", customerBill="
				+ customerBill + "]";
	}

	public static void main(String[] args) {
		Customer c = Customer.getCustomerObject();
		System.out.println(c);

	}

}

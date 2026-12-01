package com.nit.objectclassmethods;


import java.util.Objects;

class Customer{
	
	public int customerId;
	public String customerName;
	public Customer(int customerId, String customerName) {
		super();
		this.customerId = customerId;
		this.customerName = customerName;
	}

//	@Override
//	public boolean equals(Object o) {
//		if (o == null || getClass() != o.getClass()) return false;
//		Customer customer = (Customer) o;
//		return customerId == customer.customerId && Objects.equals(customerName, customer.customerName);
//	}
//
//	@Override
//	public int hashCode() {
//		return Objects.hash(customerId, customerName);
//	}
}

public class EqualsMethod {
	public static void main(String[] args) {

		Customer c1=new Customer(1,"Manoj");
		Customer c2=new Customer(1,"Manoj");
         System.out.println(c1==c2);//false
         System.out.println(c1.equals(c2));//false
         System.out.println(c1.hashCode()==c2.hashCode());//false
         
		
	}

}

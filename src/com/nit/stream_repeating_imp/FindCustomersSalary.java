package com.nit.stream_repeating_imp;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FindCustomersSalary {
	

	public static void main(String[] args) {


		List<Customer> cust=new ArrayList<Customer>();

		cust.add(new Customer(1,"Manoj1",50000D));
		cust.add(new Customer(3,"Mano2",45000D));
		cust.add(new Customer(5,"Manoj3",650000D));
		cust.add(new Customer(2,"Manoj4",43000D));
		cust.add(new Customer(2,"Manoj5",53000D));
		cust.add(new Customer(6,"Manoj6",25000D));

		cust.stream().filter(customer->customer.getSalary()>=50000.0).forEach(name->System.out.println(name.getName()));


		final Map<Integer, Double> collect = cust.stream().collect(Collectors.groupingBy(Customer::getId, Collectors.summingDouble(Customer::getSalary)));
		System.out.println(collect);
	}

}

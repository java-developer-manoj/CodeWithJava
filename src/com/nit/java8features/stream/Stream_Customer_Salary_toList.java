package com.nit.java8features.stream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

record Customer(Integer id, String name, Double salary) {

}
public class Stream_Customer_Salary_toList {

	public static void main(String[] args) {

		ArrayList<Customer> al=new ArrayList<Customer>();
		al.add(new Customer(1,"Sai",50000.0));
		al.add(new Customer(3,"Sheshi",48000.0));
		al.add(new Customer(4,"Manoj",55000.0));
		al.add(new Customer(5,"Venkatesh",40000.0));
		al.add(new Customer(2,"Praveen",35000.0));
		al.add(new Customer(6,"Jai",52000.0));

		final List<String> collect = al.stream().filter(e -> e.salary() >= 50000).map(Customer::name).collect(Collectors.toList());
		System.out.println(collect);
	}

}

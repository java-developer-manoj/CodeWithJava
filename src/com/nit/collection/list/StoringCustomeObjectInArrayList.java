package com.nit.collection.list;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Employee {

	public int empId;
	public String empName;

	public Employee(int empId, String empName) {
		super();
		this.empId = empId;
		this.empName = empName;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + "]";
	}

}

public class StoringCustomeObjectInArrayList {

	public static void main(String[] args) {

		List<Employee> al = new ArrayList<Employee>();
		al.add(new Employee(4, "Manoj"));
		al.add(new Employee(2, "Nithin"));
		al.add(new Employee(1, "Venky"));
		al.add(new Employee(3, "Raj"));
		al.forEach(System.out::println);
	}

}

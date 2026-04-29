package com.nit.java8features.functionalinterface;

import java.util.Scanner;
import java.util.function.Supplier;

/*
 * It is a predefined functional interface available in java.util.function sub package. 
 *
 * It provides an abstract method get() which does not take any argument but produces/supply a value of type T
 * 
 *  public abstract T get();
 *
 */

class Employee {
	int empId;
	String empName;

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

public class SupplierExample {

	public static void main(String[] args) {

		Supplier<String> s = () -> "Manoj Varma";
		String name = s.get();
		System.out.println(name);

		Supplier<Employee> s1 = () -> {

			System.out.print("Enter Employee Id :");
			Scanner sc = new Scanner(System.in);
			int id = sc.nextInt();
			System.out.print("Enter Employee Name :");
			String empName = sc.next();
			Employee emp = new Employee(id, empName);
			return emp;
		};

		Employee employee = s1.get();
		System.out.println(employee);

	}

}

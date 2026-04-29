package com.nit.collection.set;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Employee implements Comparable<Employee> {

	Integer empId;
	String empName;
	Double salary;

	public Employee(Integer empId, String empName, Double salary) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", salary=" + salary + "]";
	}

	@Override
	public int compareTo(Employee o) {
		return Integer.compare(this.empId,o.empId);
	}

}

public class EmployeeComparable {

	public static void main(String[] args) {

		ArrayList<Employee> al = new ArrayList<Employee>();
		al.add(new Employee(1, "Manoj", 50000.0));
		al.add(new Employee(2, "Venkatesh", 40000.0));
		al.add(new Employee(5, "Jay", 30000.0));
		al.add(new Employee(3, "Raju", 10000.0));
		al.add(new Employee(4, "Nithin", 20000.0));

		Collections.sort(al);
		System.out.println(al);
		
		
	}

}

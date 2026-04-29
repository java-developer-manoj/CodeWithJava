package com.nit.objectclassmethods;

import java.util.Objects;

class Employee {

	public int empId;
	public String empName;

	public Employee(int empId, String empName) {
		super();
		this.empId = empId;
		this.empName = empName;
	}


	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass()) return false;
		if (o instanceof Employee) {
			Employee employee = (Employee) o;
			return empId == employee.empId && Objects.equals(empName, employee.empName);
		}
		return false;
	}

	@Override
	public int hashCode() {
		return Objects.hash(empId, empName);
	}
}

class Department {

	public int deptId;
	public String deptName;

	public Department(int deptId, String deptName) {
		super();
		this.deptId = deptId;
		this.deptName = deptName;
	}

}

public class EqualsMethodComparingTwoDifferentClassObject {

	public static void main(String[] args) {
		
		Employee emp1=new Employee(1, "Manoj");
		Employee emp2=new Employee(1, "Manoj");
		System.out.println(emp1.equals(emp2));//true
		Department d=new Department(1, "Manoj");
		System.out.println(emp1.equals(d));//false &&comparison fails
		
		System.out.println(emp1.equals(null));//false
		/*
		 * Instance operator return false when it compare null with object
		 */

	}

}

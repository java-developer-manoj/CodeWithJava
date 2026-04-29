package com.nit.copyconstructor;

public class EmployeeManagerTest {

	public static void main(String[] args) {

		Employee emp = new Employee(1, "Manoj");
		Manager m = new Manager(emp);
		System.out.println(m);
	}

}

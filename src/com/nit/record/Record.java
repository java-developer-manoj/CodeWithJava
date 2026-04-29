package com.nit.record;
/*
 * introduced form java 17
 * 
 * it is mainly used to consice our code and as well as remove bioler plate 
 * it is a keyword which is used to define record it is extending from java.lang.record
 * whenever we write a record key before  then automatically one constructor is generated for our record  it is known as canonical constructor
 * if we want write our own constructor in record class then it is called compact constructor
 * 
 * record can implements any record but can't extend any class because by default its extend java.lang.record
 * 
 * we can't write instance variables and instance block
 * 
 * we can write instance method
 *  we can write static variables,static methods and static blocks
 * 
 * we can't inherit the record class because its internally final
 * 
 * we can't write setter method because by default variables final record doesn't provide setter facility.
 *
 * Can Record Extend a Class? NO

Reason:

Record already extends java.lang.Record

Java does not support multiple inheritance
 */

 record Employee(int empId, String empName){
	public static int x = 100;


	public void check(Employee emp) {
		if (emp.empId == 1) {
			System.out.println("Non Static Method!!");
			System.out.println(emp.empName);
		} else {
			System.out.println("Employee Not Available who's id is :1");
		}
	}

	public static void check() {
		System.out.println("Hello Static Method!!");
	}

	static {
		System.out.println("Static Block!!");
		System.out.println(x);
	}

}

public class Record  {

	public static void main(String[] args) {

		Employee emp = new Employee(1, "Manoj");
		emp.check(emp);
		System.out.println(emp);

		Employee.check();
	}

}

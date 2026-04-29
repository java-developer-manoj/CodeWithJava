package com.nit.inheritance;

class Employee {

	protected int empId;
	protected String empName;
	protected double empSalary;

	public Employee(int empId, String empName, double empSalary) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empSalary = empSalary;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", empSalary=" + empSalary + "]";
	}

}

class PermanentEmployee extends Employee {
	protected String department;
	protected String designation;

	public PermanentEmployee(int empId, String empName, double empSalary, String department, String designation) {
		super(empId, empName, empSalary);
		this.department = department;
		this.designation = designation;
	}

	@Override
	public String toString() {
		return "PermanentEmployee [department=" + department + ", designation=" + designation + ", empId=" + empId
				+ ", empName=" + empName + ", empSalary=" + empSalary + "]";
	}
}

public class SingleLevelInheritanceWithEmployee {

	public static void main(String[] args) {
		PermanentEmployee pe = new PermanentEmployee(1, "Manoj", 50000, "Computer", "Java Developer");
		System.out.println(pe);
	}

}

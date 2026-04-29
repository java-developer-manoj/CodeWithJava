package com.nit.java8features.stream;

import java.util.*;
import java.util.stream.Collectors;

class Employee implements Comparable<Employee> {
	private Integer empId;
	private String empName;
	private Double empSalary;

	public Employee(Integer empId, String empName, Double empSalary) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empSalary = empSalary;
	}

	public Integer getEmpId() {
		return empId;
	}

	public void setEmpId(Integer empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public Double getEmpSalary() {
		return empSalary;
	}

	public void setEmpSalary(Double empSalary) {
		this.empSalary = empSalary;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", empSalary=" + empSalary + "]";
	}

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass()) return false;
		Employee employee = (Employee) o;
		return Objects.equals(empId, employee.empId) && Objects.equals(empName, employee.empName) && Objects.equals(empSalary, employee.empSalary);
	}

	@Override
	public int hashCode() {
		return Objects.hash(empId, empName, empSalary);
	}

	@Override
	public int compareTo(Employee o) {
		return Integer.compare(this.empId,o.empId);
	}
}

public class Stream_Distinct {

	public static void main(String[] args) {

		List<Employee> list = List.of(new Employee(1, "Manoj", 50000.0), new Employee(1, "Manoj", 50000.0),
				new Employee(1, "Nithin", 60000.0), new Employee(3, "Venkatesh", 40000.0),
				new Employee(5, "Venkatesh", 40000.0), new Employee(4, "Ajay", 45000.0)

		);

		System.out.println(list.stream().distinct().sorted().collect(Collectors.toList()));

	}

}

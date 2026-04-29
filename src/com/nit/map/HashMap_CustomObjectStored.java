package com.nit.map;

import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@Setter
@Getter
class Employee {

	private Integer empId;
	private String empName;
	private Double empSalary;

    public Employee(Integer empId, String empName, Double empSalary) {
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

public class HashMap_CustomObjectStored {

	public static void main(String[] args) {

		HashMap<Employee, String> map = new HashMap<Employee, String>();
		map.put(new Employee(2, "Manoj", 52000.0), "Hyderabad");
		map.put(new Employee(1, "Nithin", 45000.0), "Vizag");
		map.put(new Employee(4, "Anji", 75000.0), "Mumbai");
		map.put(new Employee(3, "Venky", 42000.0), "Pune");
		map.put(new Employee(5, "Raju", 65000.0), "Chennai");

		final Set<Map.Entry<Employee, String>> entries = map.entrySet();
		System.out.println(entries);
		map.forEach((k, v) -> System.out.println(k + " :" + v));

	}

}

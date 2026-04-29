package com.nit.collection.set;

import java.util.Comparator;
import java.util.TreeSet;

class Employe {

	private Integer empId;
	private String empName;
	private Integer empAge;

	public Employe(Integer empId, String empName, Integer empAge) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empAge = empAge;
	}

	@Override
	public String toString() {
		return "Employe [empId=" + empId + ", empName=" + empName + ", empAge=" + empAge + "]";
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

	public Integer getEmpAge() {
		return empAge;
	}

	public void setEmpAge(Integer empAge) {
		this.empAge = empAge;
	}

}

public class TreeSet_Comparator {

	public static void main(String[] args) {

		TreeSet<Employe> ts1 = new TreeSet<Employe>(Comparator.comparingInt(Employe::getEmpId));
		ts1.add(new Employe(115, "Manoj", 21));
		ts1.add(new Employe(113, "Nithin", 22));
		ts1.add(new Employe(112, "Venkatesh", 23));
		ts1.add(new Employe(114, "Raju", 23));

		System.out.println("Ascending Order Based on Id :");
		ts1.forEach(System.out::println);

		TreeSet<Employe> ts2 = new TreeSet<>((e1, e2) -> e2.getEmpId() - e1.getEmpId());
		ts2.add(new Employe(115, "Manoj", 21));
		ts2.add(new Employe(113, "Nithin", 22));
		ts2.add(new Employe(112, "Venkatesh", 23));
		ts2.add(new Employe(114, "Raju", 23));

		System.out.println("Descending Order Based on Id :");
		ts2.forEach(System.out::println);

		TreeSet<Employe> ts3 = new TreeSet<Employe>(Comparator.comparing(Employe::getEmpName));
		ts3.add(new Employe(115, "Manoj", 21));
		ts3.add(new Employe(113, "Nithin", 22));
		ts3.add(new Employe(112, "Venkatesh", 23));
		ts3.add(new Employe(114, "Raju", 23));

		System.out.println("Ascending Order Based on Name :");
		ts3.forEach(System.out::println);

		TreeSet<Employe> ts4 = new TreeSet<Employe>((e1, e2) -> e2.getEmpName().compareTo(e1.getEmpName()));
		ts4.add(new Employe(115, "Manoj", 21));
		ts4.add(new Employe(113, "Nithin", 22));
		ts4.add(new Employe(112, "Venkatesh", 23));
		ts4.add(new Employe(114, "Raju", 23));

		System.out.println("Descending Order Based on Name :");
		ts4.forEach(System.out::println);

		TreeSet<Employe> ts5 = new TreeSet<Employe>(Comparator.comparing(Employe::getEmpAge));
		ts5.add(new Employe(115, "Manoj", 21));
		ts5.add(new Employe(113, "Nithin", 22));
		ts5.add(new Employe(112, "Venkatesh", 23));
		ts5.add(new Employe(114, "Raju", 24));

		System.out.println("Ascending Order Based on Age :");
		ts5.forEach(System.out::println);

		TreeSet<Employe> ts6 = new TreeSet<Employe>((e1, e2) -> e2.getEmpAge().compareTo(e1.getEmpAge()));
		ts6.add(new Employe(115, "Manoj", 21));
		ts6.add(new Employe(113, "Nithin", 22));
		ts6.add(new Employe(112, "Venkatesh", 23));
		ts6.add(new Employe(114, "Raju", 24));

		System.out.println("Descending Order Based on Age :");
		ts6.forEach(System.out::println);

	}

}

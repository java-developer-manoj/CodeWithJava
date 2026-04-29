package com.nit.copyconstructor;

public class Manager {
	private int managerId;
	private String managerName;

	public Manager(Employee emp) {
		this.managerId = emp.getEmpId();
		this.managerName = emp.getEmpName();
	}

	@Override
	public String toString() {
		return "Manager [managerId=" + managerId + ", managerName=" + managerName + "]";
	}

}

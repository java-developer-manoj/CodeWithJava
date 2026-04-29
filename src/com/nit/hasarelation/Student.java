package com.nit.hasarelation;

public class Student {
	private int sudentId;
	private String studentName;
	private String studentMobileNumber;



	@Override
	public String toString() {
		return "Student [sudentId=" + sudentId + ", studentName=" + studentName + ", studentMobileNumber="
				+ studentMobileNumber + "]";
	}

	public Student(int sudentId, String studentName, String studentMobileNumber) {
		super();
		this.sudentId = sudentId;
		this.studentName = studentName;
		this.studentMobileNumber = studentMobileNumber;
	}

}

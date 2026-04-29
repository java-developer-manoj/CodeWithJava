package com.nit.inheritance;

class Student1 {

	protected int studentId;
	protected String studentName;
	protected String studentAddress;
	protected double studentFee;

	public Student1(int studentId, String studentName, String studentAddress, double studentFee) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
		this.studentAddress = studentAddress;
		this.studentFee = studentFee;
	}

	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", studentName=" + studentName + ", studentAddress=" + studentAddress
				+ ", studentFee=" + studentFee + "]";
	}

}

class Science1 extends Student1 {

	protected int physics;
	protected int chemistry;

	public Science1(int studentId, String studentName, String studentAddress, double studentFee, int physics,
			int chemistry) {
		super(studentId, studentName, studentAddress, studentFee);
		this.physics = physics;
		this.chemistry = chemistry;
	}

	@Override
	public String toString() {
		return "Science [physics=" + physics + ", chemistry=" + chemistry + ", studentId=" + studentId
				+ ", studentName=" + studentName + ", studentAddress=" + studentAddress + ", studentFee=" + studentFee
				+ "]";
	}

}

class PCM1 extends Science1 {

	protected int maths;

	public PCM1(int studentId, String studentName, String studentAddress, double studentFee, int physics, int chemistry,
			int maths) {
		super(studentId, studentName, studentAddress, studentFee, physics, chemistry);
		this.maths = maths;
	}

	@Override
	public String toString() {
		return "PCM [maths=" + maths + ", physics=" + physics + ", chemistry=" + chemistry + ", studentId=" + studentId
				+ ", studentName=" + studentName + ", studentAddress=" + studentAddress + ", studentFee=" + studentFee
				+ "]";
	}

}

public class MultiLevelInheritance {

	public static void main(String[] args) {
		PCM1 p = new PCM1(1, "Manoj", "Hyderabad", 50000, 89, 91, 93);
		System.out.println(p);
	}

}

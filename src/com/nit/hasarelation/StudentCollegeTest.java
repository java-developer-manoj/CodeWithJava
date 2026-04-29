package com.nit.hasarelation;

public class StudentCollegeTest {

	public static void main(String[] args) {
		Student st = new Student(1, "Manoj", "8897367043");

		College clg = new College("Vagdevi Degree College", "Mancherial", st);
		System.out.println(clg);

	}

}

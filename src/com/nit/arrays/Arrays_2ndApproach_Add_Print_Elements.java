package com.nit.arrays;

import java.util.Arrays;

class Student {
	int studentId;
	String studentName;

	public Student(int studentId, String studentName) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
	}

	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", studentName=" + studentName + "]";
	}

}

public class Arrays_2ndApproach_Add_Print_Elements {

	/*
	 * 
	 * when we know the array size and elements we use 2nd approach
	 */
	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 4, 5, 6, 7 };
		System.out.println(Arrays.toString(arr));

		int i1 = 1, i2 = 2, i3 = 3;
		int arr1[] = { i1, i2, i3 };
		System.out.println(Arrays.toString(arr1));
		
		Student s1 = new Student(1, "Manoj");
		Student s2 = new Student(2, "Nithin");
		Student s3 = new Student(3, "Venky");
		Student s4 = new Student(4, "Raju");
		Student st[] = { s1, s2, s3, s4 };
		System.out.println(Arrays.toString(st));

	}

}

package com.nit.arrays;

import java.util.Scanner;

public class Array_PrintMoreThanSize {

	public static void main(String[] args) {
		
		//ArrayIndexOutOfBounds Exception
		System.out.println("Enter array Size:");
		Scanner sc = new Scanner(System.in);
		int size = sc.nextInt();
		int arr[] = new int[size];
		for (int i = 0; i < arr.length; i++) {
			System.out.println("Enter " + (i + 1) + " Element :");
			arr[i] = sc.nextInt();
		}

		// for loop approach
		System.out.println("Array Elements are By Using forloop:");
		for (int i = 0; i < arr.length+1; i++) {
			System.out.print(arr[i] + "  ");
		}
		/*
		 * Array Elements are By Using forloop: 1 2 3 4 5 Exception in thread "main"
		 * java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
		 * at
		 * com.nit.arrays.Array_PrintMoreThanSize.main(Array_PrintMoreThanSize.java:20)
		 */
	}

}

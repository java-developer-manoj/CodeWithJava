package com.nit.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Array_FillWithSpecificElement {

	public static void main(String[] args) {

		int arr[] = { 32, 98, 79, 31, 53, 47, 29 };
		Scanner sc = new Scanner(System.in);
		System.out.println(
				"Enter Your Choice!!\n 1.Fill all the indexs with same value \n 2.Fill the elements within the reqiured range!!");
		int choice = sc.nextInt();

		if (choice == 1) {
			System.out.println("Enter your Element!!");
			int element = sc.nextInt();
			fill(arr, element);

		} else if (choice == 2) {

			System.out.println("Enter your Element!!");
			int element = sc.nextInt();
			System.out.println("Enter start index!!");
			int start = sc.nextInt();
			System.out.println("Enter end index!!");
			int end = sc.nextInt();
			fill(arr, start, end, element);

		} else {
			System.out.println("Invalid Choice!!");
		}

	}

	public static void fill(int arr[], int element) {
		for (int i = 0; i < arr.length; i++) {
			arr[i] = element;
		}
		System.out.println(Arrays.toString(arr));
	}

	public static void fill(int arr[], int start, int end, int element) {
		for (int i = 0; i < arr.length; i++) {
			if (i >= start && i <= end) {
				arr[i] = element;
			}

		}
		System.out.println(Arrays.toString(arr));
	}

}

package com.nit.arrays;

import java.util.Scanner;

public class Array_Find_Smallest_Largest_Element_UserChoice {

	public static void main(String[] args) {

		int arr[] = { 32, 98, 79, 31, 53, 47, 29 };
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Choice!!\n 1.Find Smallest!! \n 2.Find Largest!!");
		int choice = sc.nextInt();

		if (choice == 1) {
			System.out.println("Enter which smallest Element you want !!");
			int smallest = sc.nextInt();
			smallest(arr, smallest);

		} else if (choice == 2) {

			System.out.println("Enter which Largest Element you want !!");
			int largest = sc.nextInt();
			largest(arr, largest);

		} else {
			System.out.println("Invalid Choice!!");
		}

	}

	public static void smallest(int arr[], int smallest) {
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {

				if (arr[i] > arr[j]) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
			if (i == smallest - 1) {
				System.out.println("The " + smallest + " smallest Element is " + arr[i]);
				break;
			}
		}
	}

	public static void largest(int arr[], int largest) {
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {

				if (arr[i] < arr[j]) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
			if (i == largest - 1) {
				System.out.println("The " + largest + " largest Element is " + arr[i]);
				break;
			}
		}
	}

}

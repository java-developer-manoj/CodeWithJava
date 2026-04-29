package com.nit.sorting;

import java.util.Scanner;

public class LinearSearch {

	public static void main(String[] args) {

		int arr[] = { 1, 19, 98, 34, 54, 7 };
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter search Element :");
		int searchElemet = sc.nextInt();
		boolean linearSearch = linearSearch(arr, searchElemet);
		if (linearSearch)
			System.out.println("Element found!!");
		else
			System.out.println("Element not found!!");
	}

	public static boolean linearSearch(int arr[], int searchElemet) {

		int flag = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == searchElemet) {
				System.out.println("Element " + searchElemet + " is in the index position :" + i);
				flag = 1;
			}
		}
		if (flag == 1)
			return true;
		else
			return false;
	}

}

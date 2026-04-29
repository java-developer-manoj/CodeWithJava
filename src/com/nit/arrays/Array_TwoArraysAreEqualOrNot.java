package com.nit.arrays;

import java.util.Arrays;

public class Array_TwoArraysAreEqualOrNot {

	public static void main(String[] args) {

		int arr1[] = { 1, 2, 7, 5, 0 };
		int arr2[] = { 1, 2, 5, 7, 0 };

		Arrays.sort(arr1);
		Arrays.sort(arr2);
		boolean check = checkEqual(arr1, arr2);
		System.out.println(check);

	}

	public static boolean checkEqual(int arr1[], int arr2[]) {
		int flag = 0;
		int count = 0;
		if (arr1.length == arr2.length) {
			for (int i = 0; i < arr1.length; i++) {
				for (int j = 0; j < arr2.length; j++) {

					if (arr1[i] == arr2[j]) {
						flag = 1;
					} else {
						flag = 0;
					}

				}

			}
		}

		if (flag == 1)
			return true;
		else
			return false;
	}

}

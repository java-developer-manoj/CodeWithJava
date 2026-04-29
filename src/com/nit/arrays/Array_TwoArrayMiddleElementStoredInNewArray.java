package com.nit.arrays;

import java.util.Arrays;

public class Array_TwoArrayMiddleElementStoredInNewArray {

	public static void main(String[] args) {

		int arr1[] = { 1, 2, 3};
		int arr2[] = { 1, 2, 3 };

		if (arr1.length == arr2.length) {
			int mid = arr1.length / 2;
			int newArr[] = new int[2];
			newArr[0] = arr1[mid];
			newArr[1] = arr2[mid];
			System.out.println(Arrays.toString(newArr));

		} else {
			int mid1 = arr1.length / 2;
			int mid2 = arr2.length / 2;
			int newArr[] = new int[2];
			newArr[0] = arr1[mid1];
			newArr[1] = arr2[mid2];
			System.out.println(Arrays.toString(newArr));

		}

	}

}

package com.nit.arrays;

public class Array_15Appears_First_OR_Last {
	/*
	 * Given an array of integers, return true if 15 appears as either the first or
	 * last element in the array. The array will be length 1 or more.
	 * 
	 */
	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 15 };

		boolean result = _15_Appears(arr);
		System.out.println(result);

	}

	public static boolean _15_Appears(int arr[]) {
		if (arr.length >= 1) {
			if (arr[0] == 15 || arr[arr.length - 1] == 15)
				return true;
			else
				return false;

		} else {
			return false;
		}
	}

}

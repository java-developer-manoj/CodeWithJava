package com.nit.arrays;

public class Array_TwoArrays_First_Last_ElementSame {

	public static void main(String[] args) {

		int arr1[] = { 11, 222, 44, 33, 55, 65, 66, 78 };
		int arr2[] = { 11, 2, 9, 29, 63, 98, 73, 78 };
		boolean result = firstLastEquals(arr1, arr2);
		System.out.println(result);

	}

	public static boolean firstLastEquals(int arr1[], int arr2[]) {
		if (arr1.length >= 1 && arr2.length >= 1) {
			if (arr1[0] == arr2[0] && arr1[arr1.length - 1] == arr2[arr2.length - 1])
				return true;
			else
				return false;

		} else {
			return false;
		}
	}

}

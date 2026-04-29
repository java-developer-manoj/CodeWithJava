package com.nit.arrays;

import java.util.Arrays;

public class Array_Contain_2_And_3 {

	public static void main(String[] args) {

		int arr[] = { 1, 2, 4, 5 };
		boolean anyMatch = Arrays.stream(arr).anyMatch(num -> num == 2 || num == 3);
		System.out.println(anyMatch);

		boolean contain = contain(arr);
		System.out.println(contain);
	}

	public static boolean contain(int arr[]) {
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == 2 || arr[i] == 3)
				return true;
		}
		return false;
	}
}

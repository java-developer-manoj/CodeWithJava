package com.nit.arrays;

import java.util.Arrays;

public class Array_Add_Sub_Mul {

	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 4, 5 };
		int[] calculate = calculate(arr);
		System.out.println(Arrays.toString(calculate));

	}

	public static int[] calculate(int arr[]) {

		int sum = arr[0];
		int mul = arr[0];
		int sub = arr[0];
		for (int i = 1; i < arr.length; i++) {
			sum += arr[i];
			sub -= arr[i];
			mul *= arr[i];
		}

		return new int[] { sum, sub, mul };

	}

}

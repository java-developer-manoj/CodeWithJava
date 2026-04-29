package com.nit.arrays;

import java.util.Arrays;

public class Array_Reverse_Order {

	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
		int newArr[] = new int[arr.length];
		int flag = 0;
		for (int i = arr.length - 1; i >= 0; --i) {
			newArr[flag] = arr[i];
			flag++;
		}
		System.out.println(Arrays.toString(newArr));

	}

}

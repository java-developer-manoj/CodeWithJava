package com.nit.sorting;

import java.util.Arrays;

public class SelectionSort_DescendingOrder {

	public static void main(String[] args) {

		int arr[] = { 21, 32, 22, 43 };

		int min = 0;
		int temp;

		for (int i = 0; i < arr.length; i++) {
			min = i;

			for (int j = i + 1; j < arr.length; j++) {

				if (arr[j] > arr[min]) {
					min = j;
				}
			}
			temp = arr[i];
			arr[i] = arr[min];
			arr[min] = temp;
		}
		System.out.println(Arrays.toString(arr));
	}

}

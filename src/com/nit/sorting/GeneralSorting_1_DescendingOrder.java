package com.nit.sorting;

import java.util.Arrays;

public class GeneralSorting_1_DescendingOrder {

	public static void main(String[] args) {

		int arr[] = { 21, 32, 22, 43, 34, 54, 65, 39, 87, 99, 7 };

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				if (arr[i] > arr[j]) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}

		}
		System.out.println(Arrays.toString(arr));

	}

}

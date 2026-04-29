package com.nit.sorting;

import java.util.Arrays;

public class GeneralSorting_1_AscendingOrder {

	public static void main(String[] args) {
		
		
		String ar[]= {"aakd"};
		
		
		
		int arr[] = { 21, 32, 22, 43};

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				if (arr[i] < arr[j]) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}

		}
		System.out.println(Arrays.toString(arr));

	}

}

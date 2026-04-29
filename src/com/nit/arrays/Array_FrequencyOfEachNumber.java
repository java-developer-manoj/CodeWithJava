package com.nit.arrays;

public class Array_FrequencyOfEachNumber {

	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 4, 5, 6, 6, 3, 2, 2, 2, 3, 4, 6, 5 };
		int count;
		for (int i = 0; i < arr.length; i++) {
			count = 1;
			if (arr[i] == '*') {
				continue;
			}
			for (int j = i + 1; j < arr.length; j++) {

				if (arr[i] == arr[j]) {
					count++;
					arr[j] = '*';
				}

			}

			System.out.println(arr[i] + " frequency is :" + count);

		}

	}

}

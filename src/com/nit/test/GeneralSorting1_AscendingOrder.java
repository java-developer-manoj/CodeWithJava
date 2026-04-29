package com.nit.test;

public class GeneralSorting1_AscendingOrder {

	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 4, 55, 66, 77, 88 };
		int start = 0;
		int end = arr.length - 1;
		int mid = (start + end) / 2;
		int searchElement = 88;
		while (start <= end) {
			if (arr[mid] == searchElement) {
				System.out.println(searchElement + " : " + mid);
				break;
			} else if (arr[mid] < searchElement) {
				start = mid + 1;
			} else if (arr[mid] > searchElement) {
				end = mid - 1;
			}
			mid = (start + end) / 2;
		}
		if (start > end) {
			System.out.println("Element not found!!");
		}
	}

}

package com.nit.sorting;

import java.util.Scanner;

public class BinarySearch {

	public static void main(String[] args) {
// it will work with only sorted array
		int arr[] = { 1, 2, 5, 6, 7 };
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter search Element :");
		int searchElement = sc.nextInt();
		int start = 0;
		int end = arr.length - 1;
		int mid = (start + end) / 2;

		while (start <= end) {
			if (arr[mid] == searchElement) {
				System.out.println("Element found in the index :" + mid);
				break;
			} else if (arr[mid] < searchElement) {
				start = mid + 1;
			} else if (arr[mid] > searchElement) {
				end = mid - 1;
			}
			mid = (start + end) / 2;
		}
		if (start > end)
			System.out.println("Element not found!!");

	}

}

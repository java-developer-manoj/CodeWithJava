package com.nit.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Array_ArrayCopyWithExtraElementAdded {

	public static void main(String[] args) {

		int arr[] = { 1, 4, 3, 6, 5, 7, 8, 9, 2 };

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter how many elements you want to add Extra!!");
		int choice = sc.nextInt();
		int[] newArr = Arrays.copyOf(arr, arr.length+choice);

		int index = arr.length;
		for (int i = 0; i < choice; i++) {
			System.out.println("Enter Extra Elements You Want to Add!!");
			int element = sc.nextInt();
			newArr[index] = element;
			index++;
		}
		System.out.println("Old Array :" + Arrays.toString(arr));
		System.out.println("New Array :" + Arrays.toString(newArr));

	}

}

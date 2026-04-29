package com.nit.arrays;

import java.util.Scanner;

public class Array_1stApproach_StoreElementes_PrintElements {
/*
 * 
 * when we know the array size and we don't know the values then we should use 1st approach
 * int arr[]=new int[5];
 */
	public static void main(String[] args) {



		System.out.println("Enter array Size:");
		Scanner sc = new Scanner(System.in);
		int size = sc.nextInt();
		int arr[] = new int[size];
		for (int i = 0; i < arr.length; i++) {
			System.out.println("Enter " + (i + 1) + " Element :");
			arr[i] = sc.nextInt();
		}

		System.out.println("Array Elements are :");
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + "  ");
		}
	}

}

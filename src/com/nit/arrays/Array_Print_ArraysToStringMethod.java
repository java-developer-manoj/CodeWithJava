package com.nit.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Array_Print_ArraysToStringMethod {

	public static void main(String[] args) {

		System.out.println("Enter array Size:");
		Scanner sc = new Scanner(System.in);
		int size = sc.nextInt();
		int arr[] = new int[size];
		for (int i = 0; i < arr.length; i++) {
			System.out.println("Enter " + (i + 1) + " Element :");
			arr[i] = sc.nextInt();
		}

		// for loop approach
		System.out.println("Array Elements are By Using forloop:");
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + "  ");
		}

		System.out.println(arr);//[I67854 hashcode of the int array
      
		System.out.println(arr.getClass().getName());//[I only int array symbol
		
		
		// Arrays.toString(arr)
		System.out.println("Array Elements are By Using Arrays.toString()method:");
		System.out.println(Arrays.toString(arr));

	}

}

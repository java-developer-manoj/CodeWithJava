package com.nit.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Array_ReverseElementsUserChoice {

	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8 };
		System.out.println("Enter How many Elements you want to reverse!!");
		Scanner sc = new Scanner(System.in);
		int userChoice = sc.nextInt();
		int index = 0;
		int newArr[] = new int[arr.length];
		for (int i = arr.length - 1; i >= arr.length - userChoice; i--) {
			newArr[index] = arr[i];
			index++;
		}

		for (int i = 0; i < arr.length - userChoice; i++) {
			newArr[index] = arr[i];
			index++;
		}
		System.out.println(Arrays.toString(newArr));

	}

}

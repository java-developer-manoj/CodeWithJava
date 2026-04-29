package com.nit.exceptionhandling;

/*
 * whenever we try to access the index which is not available,out of the bond
 * then we will get a ArrayIndexOutOfBoundException
 */
public class ArrayIndexOutOfBoundExceptionExample {

	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 4, 5 };

		System.out.println(arr[5]);

	}

}

package com.nit.exceptionhandling;

public class NestedTryBlock {

	public static void main(String[] args) {

		/*
		 * if we place a try block inside another try block then it is called nested try
		 * block
		 * 
		 * if we have an exception in outer try block the inner try block will not be
		 * executed
		 */

		try {

			int num = 10 / 0;

			try {

				int arr[] = new int[-2];

			} catch (Exception e) {
				System.err.println(e);

			}

		} catch (Exception e) {

			System.err.println(e.getMessage());
		}

	}

}

package com.nit.arrays;

public class ArraySize_As_Zero {

	public static void main(String[] args) {

		int arr[] = new int[0];

		/*
		 * yes,we can declare array size as zero it will not generate any compile time
		 * error and as well as it will not throw any runtime error.
		 * 
		 * declaring array size as zero ,it will not allocate any memory for elements if
		 * print array size it will return 0...example for this main method String []
		 * args .if we dont pass any value from command prompt then  we print args.length it will
		 * return 0.
		 * 
		 * 
		 */
		
		System.out.println(arr.length);

	}

}

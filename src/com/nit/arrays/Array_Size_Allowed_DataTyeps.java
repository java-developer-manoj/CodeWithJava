package com.nit.arrays;

public class Array_Size_Allowed_DataTyeps {

	public static void main(String[] args) {

		byte b=5;
		short s=5;
		int i=5;
		long l=5;
		float f=5;
		double d=5;
		char c='a';
		boolean bb=true;
		String ss="5";
		
		int arr1[]=new int[b];
		System.out.println(arr1.length);
		int arr2[]=new int[s];
		System.out.println(arr2.length);
		int arr3[]=new int[i];
		System.out.println(arr3.length);

		/* int arr4[]=new int[l]; Error*/
		/*
		 * int arr5[]=new int[f]; Error
		 *  int arr6[]=new int[d];Error
		 */
		
		int arr7[]=new int[c];
		System.out.println(arr7.length);

		/*
		 * int arr8[]=new int[bb]; Error
		 * int arr9[]=new int[ss]; Error
		 */
		
	}

}

package com.nit.arrays;

import java.util.Arrays;

public class Array_RemoveDuplicate {

	public static void main(String[] args) {

		
		int arr[]= {1,1,1,4,6,7,8,5,3,2,2,2,3,3,8};
		Arrays.sort(arr);
		
		int index=0;
		for(int i=0;i<arr.length-1;i++)
		{
			if(arr[i]!=arr[i+1])
			{
				arr[index]=arr[i];
				index++;
			}
		}
		arr[index]=arr[arr.length-1];
		for(int i=0;i<=index;i++) {
			 System.out.print(arr[i]+" ");
		}
		
	}

}

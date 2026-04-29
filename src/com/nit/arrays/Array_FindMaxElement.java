package com.nit.arrays;

public class Array_FindMaxElement {

	public static void main(String[] args) {

        int arr[]= {1,2,43,22,54,78,85,98,91,32,4};
	
        int max=arr[0];
        for(int i=0;i<arr.length;i++)
        {
        	if(arr[i]>max)
        	{
        		max=arr[i];
        	}
        }
        System.out.println(max);
        
		
	}

}

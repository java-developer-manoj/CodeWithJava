package com.nit.arrays;
/*
  In Order to store multiple values we will use array,it is fixed size,in
  order to print array values we will use Arrays.toString();method

An array is:
============
-A fixed-size
-Indexed
-homogeneous (same data type)
-object in Java (yes, arrays are objects!)
int[] arr = new int[5];
-Stored in heap
-Default values assigned automatically
-Accessed using index (0-based
   */
public class Arrays_Theory {

    public static void main(String[] args) {
        int arr[]={1,2,3,4};
    /*
    To iterate array elements we can use for each loop or for loop
     */
        for(int i:arr)
            System.out.println(i);
        System.out.println("-------------");
        for(int i=0;i<arr.length;i++)
            System.out.println(arr[i]);

//        arr[4]=10; here no compile time error while running we will get array index out of bound exception
//        System.out.println(arr[4]);Arrays is fixed size we can't store out of index

       // Tells Java what type of array you want.

        int[] arr1;      // preferred
        int arr2[];      // valid but old-style

//✔ No memory allocated
//✔ No size defined
//✔ arr1 = null by default
//✔ arr2 = null by default





    }

}

package com.nit.arrays;

import java.util.Arrays;


/*
One-Line Memory Trick

Either

give values → Java sets size
OR

give size → you assign values later
Never both together
 */
public class PossibleWays_To_Create_Arrays {

    public static void main(String[] args) {


        /*
        Possible secnarios
         */
        int[] a = {1, 2, 3};

        int[] b = new int[]{1, 2, 3};

        int[] c = new int[3];

        c[0] = 10;
        c[1] = 20;
        c[2] = 30;

        int[] d, e;
        d= new int[]{1, 2};
        e = new int[]{3, 4};

        int arr[];
        arr=new int[5];
        arr[0]=1;
        System.out.println(Arrays.toString(arr));


        int array[];
        array=new int[]{1,2,3,5};
        System.out.println(Arrays.toString(array));

       /*
        Impossible secnarios
         */

//        int[] a = new int[3]{1, 2, 3}; // ❌ Error don't mention size here

        int arr1[];
//       arr1={1,2,3,4}; ❌ Error compile time

        int[] l;
//        l = {1, 2, 3}; // ❌Error

  //      z = new int[]{1, 2, 3};
//        int[] z; // ❌Error

//        int[] a = new int[-5]; // ❌ Runtime error Negative size

     //   int[] m = {1, 2, 3.5}; // ❌ Diff type of values

//        int[] a = new int[10.5]; // ❌ Array Size must be int


        int[] g, h[];

        g=new int[2];
        g[0]=1;


//        h=new int[2];❌ Error Becasue h is 2D Array
//        h[0]=1

        h=new int[1][2];

        int p[], o[];

        p=new int[2];
        p[0]=1;

        o=new int[2];
        o[0]=1;// here it will work


    }
}

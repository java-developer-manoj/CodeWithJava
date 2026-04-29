package com.nit.arrays;

public class Jagged_Array {
    public static void main(String[] args) {

        int arr[][]=new int[3][];
        arr[0]=new int[3];
        arr[1]=new int[4];
        arr[2]=new int[5];


        int k=1;
        for(int i=0;i< arr.length;i++)
        {

            for(int j=0;j< arr[i].length;j++)
            {
                arr[i][j]=k;
            }
            k++;
        }

        for(int a[]:arr)
        {
            for (int b:a)
            {
                System.out.print(b+" ");
            }
            System.out.println();
        }
    }
}

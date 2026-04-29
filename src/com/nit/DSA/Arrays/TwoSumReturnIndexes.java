package com.nit.DSA.Arrays;

import java.util.Arrays;

public class TwoSumReturnIndexes {
    public static void main(String[] args) {
        int arr[]={ 2, 7, 11, 15};
        int target = 9;

        int index[]=new int[2];

        for (int i = 0; i < arr.length; i++) {

            for (int j = 1; j < arr.length; j++) {

                if(arr[i]+arr[j]==target)
                {
                    index[0]=i;
                    index[1]=j;
                }

            }
        }

        System.out.println(Arrays.toString(index));
    }
}

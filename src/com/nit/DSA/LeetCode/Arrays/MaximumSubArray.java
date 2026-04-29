package com.nit.DSA.LeetCode.Arrays;

public class MaximumSubArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, -8, -6, -1, 2, 3, 4, -8};

        int maxSum = arr[0];
        int currentSum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if(currentSum>=0) {
                currentSum+=arr[i];
            }
            else{
              currentSum=arr[i];
            }
            maxSum = Math.max(maxSum, currentSum);
        }
        System.out.println(maxSum);
    }


}

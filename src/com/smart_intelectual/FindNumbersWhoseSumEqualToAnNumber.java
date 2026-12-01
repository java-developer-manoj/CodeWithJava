package com.smart_intelectual;

public class FindNumbersWhoseSumEqualToAnNumber {
    public static void main(String[] args) {


        Integer[] arr = {2, 4, 3, 6, 2, 2};
        int requiredSum = 5;

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 1; j < arr.length - 1; j++) {
                if (arr[i] + arr[j] == requiredSum) {
                    System.out.println(arr[i] + " " + arr[j]);
                   break;
                }

            }
        }
    }
}

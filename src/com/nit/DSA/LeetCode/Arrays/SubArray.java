package com.nit.DSA.LeetCode.Arrays;

import java.util.ArrayList;

public class SubArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3};
       subArray(arr);
    }

    private static void subArray(int[] arr) {

        ArrayList<ArrayList<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>()); // start with empty subset

        for (int i = 0; i < arr.length; i++) {
            int size = outer.size(); // important!

            for (int j = 0; j < size; j++) {
                ArrayList<Integer> inner = new ArrayList<>(outer.get(j));
                inner.add(arr[i]);
                outer.add(inner);
            }
        }
        System.out.println(outer);
    }

}

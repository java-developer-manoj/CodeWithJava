package com.nit.arrays;


public class LeetCodeProblem {
    public static void main(String[] args) {

        int[] nums = new int[]{1};
        int target = 0;
        final int search = searchInsert(nums, target);
        System.out.println(search);
    }

    public static int searchInsert(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == target) {
                return i;
            }

            if (target < nums[i]) {
                return i;
            }
        }

        return nums.length;


    }
}
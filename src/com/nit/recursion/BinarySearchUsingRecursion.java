package com.nit.recursion;

public class BinarySearchUsingRecursion {
    public static void main(String[] args) {
        int[] arr = {1, 3, 4, 5, 6, 8, 9,10,11};
        int target = 2;

        final long start = System.currentTimeMillis();
        final int searching = binarySearching(arr, target, 0, arr.length - 1);
        System.out.println(searching);
        final long end = System.currentTimeMillis();
        System.out.println(end-start);
    }

    private static int binarySearching(int[] arr, int target, int left, int right) {
        int mid = (left + right) / 2;

        if (left > right) {
            return -1;
        }
        if (arr[mid] == target) {
            return mid;
        } else if (arr[mid] > target) {
            return binarySearching(arr, target, left, mid - 1);
        } else {
            return binarySearching(arr, target, mid + 1, right);
        }

    }
}

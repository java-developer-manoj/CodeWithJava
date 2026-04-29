package com.nit.recursion;

public class SearchNumberFromArray {
    public static void main(String[] args) {
        int[] arr ={1,3,4,5,6,8,8,9};
        int target=9;

        final int searching = searching(arr, target, 0);
        System.out.println(searching);
    }

    private static int searching(int[] arr, int target,int index) {

        if(index==arr.length) {
            return -1;
        }
        if(arr[index]==target) {
            return index;
        }

       return searching(arr,target,index+1);

    }

}

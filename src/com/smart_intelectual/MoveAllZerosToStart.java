package com.smart_intelectual;

import java.util.Arrays;

public class MoveAllZerosToStart {
    public static void main(String[] args) {
        Integer arr[]={1,0,1,0,1,2};
        int index=arr.length-1;
        for (int i = arr.length-1; i>=0 ;i--) {
            if(arr[i]!=0){
                arr[index--]=arr[i];
            }

        }
        while (index>=0){
            arr[index--]=0;
        }
        System.out.println(Arrays.toString(arr));
    }
}

package com.smart_intelectual;

import java.util.Arrays;

public class MoveAllZerosToEnd {
    public static void main(String[] args) {
        Integer arr[]={1,0,1,0,1,2};
        int index=0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]!=0) {
                arr[index++]=arr[i];
            }
        }
        while (index<arr.length){
            arr[index++]=0;
        }
        System.out.println(Arrays.toString(arr));
    }
}

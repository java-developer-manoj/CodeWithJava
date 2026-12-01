package com.smart_intelectual;

public class MaxAndMinElement {
    public static void main(String[] args) {

        int[] arr = {10, 5, 25, 3, 40, 15};
        int min=arr[0];
        int max=arr[0];

        for (int i = 0; i < arr.length; i++) {

            if(min>arr[i]){
                min=arr[i];
            }
            if(max<arr[i]){
                max=arr[i];
            }
        }

        System.out.println(min);
        System.out.println(max);
    }

}

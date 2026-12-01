package com.smart_intelectual;

public class Factorial {
    public static void main(String[] args) {
        int num=5;
        final int recursive = recursive(num);
        System.out.println(recursive);

    }

    public static int recursive(int num){
        if(num==1){
            return num;
        }
        return num*recursive(num-1);
    }
}

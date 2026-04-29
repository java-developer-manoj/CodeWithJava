package com.nit.recursion;

public class CountNumbers {
    public static void main(String[] args) {
        int num=123456;
        final int countNumbers = countNumbers(num, 0);
        System.out.println(countNumbers);
    }

    private static int countNumbers(int num,int count) {

        if(num==0) {
        return count;
        }
         return  countNumbers(num/10,count+1);
    }
}

package com.nit.recursion;

public class ReturnNumber {
    public static void main(String[] args) {
         returnNumber(12345);
        System.out.println(rev);
    }

    static int rev=0;
    private static void returnNumber(int num) {
        if(num==0) {
            return;
        }
        rev=rev*10+num%10;
        returnNumber(num/10);
    }

}

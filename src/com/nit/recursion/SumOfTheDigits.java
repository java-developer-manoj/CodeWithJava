package com.nit.recursion;

public class SumOfTheDigits {
    public static void main(String[] args) {
        final int sumOfTheDigits = sumOfTheDigits(1234);
        System.out.println(sumOfTheDigits);
    }

    private static int sumOfTheDigits(int num) {
        if(num==0) {
            return 0;
        }
        return num%10+sumOfTheDigits(num/10);
    }


}

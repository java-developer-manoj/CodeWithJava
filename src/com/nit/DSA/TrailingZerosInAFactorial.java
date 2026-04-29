package com.nit.DSA;

public class TrailingZerosInAFactorial {
    public static void main(String[] args) {
        int num = 25;
        final int tailingZerosCount = trailingZerosCount(num);
        System.out.println(tailingZerosCount);

    }

    private static int trailingZerosCount(int num) {

        int res = 0;
        int powerOf5 = 5;

        while (num >= powerOf5) {
            res = res + (num / powerOf5);
            powerOf5 = powerOf5 * 5;
        }
        return res;
    }
}

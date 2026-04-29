package com.nit.DSA;

public class Factorial {
    public static void main(String[] args) {
        int num=5;
        final int factorial = factorial(num);
        System.out.println(factorial);
            int fact=1;
        for (int i = 1; i <=num; i++) {
            fact*=i;
        }
        System.out.println(fact);
    }

    private static int factorial(int num) {
        if (num == 1) {
            return 1;
        }
        return num * factorial(num - 1);
    }
}

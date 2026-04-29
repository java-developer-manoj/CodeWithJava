package com.nit.recursion;

public class LoopingNumbers {
    public static void main(String[] args) {
        printNumbersBoth(5);

    }

    private static void printNumbersBoth(int n) {
        if (n == 0) {
            return;
        }
        System.out.println(n);
        printNumbersBoth(n - 1);
        System.out.println(n);
    }
}

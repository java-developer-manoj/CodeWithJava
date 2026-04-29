package com.nit.recursion;

public class FibonacciSeries {
    public static void main(String[] args) {
        System.out.println(0);
        System.out.println(1);
        FibonacciNumbers(0, 1);
    }

    private static void FibonacciNumbers(int start, int next) {
        if (next == 21) return;
        int val = start + next;
        System.out.println(val);
        FibonacciNumbers(next, val);
    }



}

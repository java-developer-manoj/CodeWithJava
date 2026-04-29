package com.nit.recursion;

public class PrintHelloWorld_Nth_Times {
    public static void main(String[] args) {
        int num = 5;
        printHelloWrold(num);
    }

    private static void printHelloWrold(int num) {
        if (num == 0) return;
        System.out.println("Helloworld");
        printHelloWrold(num - 1);
    }


}

package com.nit.DSA;

public class PrimeNumbers {
    public static void main(String[] args) {
        int num = 100;
        printPrimeNumbers(num);
    }

    private static void printPrimeNumbers(int num) {

        boolean[] prime = new boolean[num + 1];
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (!prime[i]) {
                for (int j = i * i; j <= num; j = j + i) {
                    if (!prime[j]) {
                        prime[j] = true;
                    }
                }
            }
        }

        for (int i = 2; i <= num; i++) {
            if (!prime[i]) {
                System.out.println(i);
            }
        }


    }
}

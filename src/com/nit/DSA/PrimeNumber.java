package com.nit.DSA;

public class PrimeNumber {
    public static void main(String[] args) {
        int num = 17;
        System.out.println(Math.sqrt(11));
        boolean prime=primeCheck(num, (int) Math.sqrt(num), 2);
        System.out.println(prime);
    }

    private static boolean primeCheck(int num, int iteration, int i) {

        if (i>iteration) {
            return true;
        }

        return num % i != 0 && primeCheck(num, iteration, i + 1);
    }



}

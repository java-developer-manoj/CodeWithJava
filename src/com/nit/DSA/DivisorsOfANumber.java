package com.nit.DSA;

public class DivisorsOfANumber {
    public static void main(String[] args) {
        int num = 25;
        divisorsOfANumber(num);
    }

    private static void divisorsOfANumber(int num) {

        int i;
        for (i = 1; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                System.out.println(i);
            }
        }

        for (; i >= 1; i--) {
            if (num % i == 0 && i != num / i) {
                System.out.println(num / i);
            }
        }




    }
}

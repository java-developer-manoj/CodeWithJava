package com.nit.multithreading;

public class TestShop {
    public static void main(String[] args) {

        String shop = "NNNNN";
        char[] charArray = shop.toCharArray();

        int k = 0;          // closing hour
        int fanulty = 0;

        for (int j = k; j < charArray.length; j++) {
            if (charArray[j] == 'Y') {
                fanulty++;
            }
        }

        for (int l = 0; l < k; l++) {
            if (charArray[l] == 'N') {
                fanulty++;
            }
        }

        System.out.println(fanulty);
    }
}

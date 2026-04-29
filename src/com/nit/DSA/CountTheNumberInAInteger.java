package com.nit.DSA;

public class CountTheNumberInAInteger {
    public static void main(String[] args) {
        int num = 0;
        int count = count(num, 0);
        System.out.println(count);
    }

    private static int count(int num, int count) {
        if (num == 0) {
            return count;
        }
        return count(num / 10, count + 1);

    }
}

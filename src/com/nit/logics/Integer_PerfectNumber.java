package com.nit.logics;

import java.util.Scanner;

/*
 * Perfect Number
 * ----------------
 * Divisors Sum
 *
 * 6
 *
 */
public class Integer_PerfectNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Number!!");
        int num = sc.nextInt();
        int sum = 0;
        int temp = num;
        for (int i = 1; i < num; i++) {
            if (num % i == 0) {
                sum += i;
            }
        }

        if (sum == temp) System.out.println("Perfect Number!!");
        else System.out.println("Not a Perfect Number!!");

    }

}

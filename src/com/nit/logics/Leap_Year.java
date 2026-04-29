package com.nit.logics;

import java.util.Scanner;

public class Leap_Year {

    public static void main(String[] args) {

        System.out.println("Enter Year!!");
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();
        boolean leap;

        if (year % 4 == 0) {
            if (year % 100 == 0) {
                leap = year % 400 == 0;
            } else {
                leap = true;
            }

        } else {
            leap = false;
        }

        System.out.println(leap);
    }

}

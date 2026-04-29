package com.nit.logics;

public class Integer_Fibonicci_Series {

    public static void main(String[] args) {

        int num1 = 1;
        int num2 = 0;
        int num3 ;
        //1 1 2 3 5
        System.out.println(0);
        for (int i = 0; i < 10; i++) {
            num3 = num1 + num2;
            System.out.println(num3);
            num1 = num2;
            num2 = num3;
        }


    }

}

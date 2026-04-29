package com.nit.DSA;

public class HCF {
    public static void main(String[] args) {
        int num1 = 20;
        int num2 = 15;
        int hcf = hcf(num1, num2);
        System.out.println(hcf);
    }

    //
    private static int hcf(int num1, int num2) {
        while (num1!=0&&num2!=0) {

            if (num1 > num2) {
                num1 = num1%num2;
            } else {
                num2 = num2% num1;
            }
        }
        return Math.max(num1,num2);
    }
}

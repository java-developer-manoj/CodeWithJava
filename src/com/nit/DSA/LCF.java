package com.nit.DSA;

public class LCF {
    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 20;
        int lcf = lcf(num1, num2);
        System.out.println(lcf);
    }

    private static int lcf(int num1, int num2) {
         int res = Math.max(num1, num2);

        while(true){
            if (res % num1 == 0 && res % num2 == 0) {
                break;
            }
            res++;
        }
        return res;
    }
}

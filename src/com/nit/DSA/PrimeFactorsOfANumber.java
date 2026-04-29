package com.nit.DSA;

public class PrimeFactorsOfANumber {
    public static void main(String[] args) {
       int num=40;
        primeFactorsOfANumber(num);
    }

    private static void primeFactorsOfANumber(int num) {

        int i=2;
       while (i*i<=num){
           while (num%i==0)
           {
               System.out.println(i);
              num=num/i;
           }
           i++;
       }

       if(num>1){
           System.out.println(num);
       }

    }
}

package com.smart_intelectual;

public class ArmStrongNumber {
    public static void main(String[] args) {

        int num = 123;
        int temp=num;
        final int length = String.valueOf(num).length();
        double sum = 0;
        for (int i = 0; i < length; i++) {
            int n = num % 10;
            final double pow = Math.pow(n, length);
            sum += pow;
            num /= 10;
        }

        if (temp==sum){
            System.out.println("Anagram");
        }else {
            System.out.println("Not A Anagram");
        }
    }
}

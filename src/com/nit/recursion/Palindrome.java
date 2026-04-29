package com.nit.recursion;

public class Palindrome {
    public static void main(String[] args) {


        final boolean result = palindromeCheck(123321);
        System.out.println(result);
    }

    private static boolean palindromeCheck(int num) {
        final String s = String.valueOf(num);
        return palindrome(s, 0, s.length() - 1);
    }

    private static boolean palindrome(String num, int start, int end) {


        if (start >= end) {
            return true; // base case
        }

        if (num.charAt(start) != num.charAt(end)) {
            return false;
        }

        return palindrome(num, start + 1, end - 1);
    }





}

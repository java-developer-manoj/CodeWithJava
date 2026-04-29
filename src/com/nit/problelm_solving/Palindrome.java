package com.nit.problelm_solving;

public class Palindrome {

    public static void main(String[] args) {

        int palindrome = 121121;
        int temp = palindrome;
        int reverse = 0;

        while (palindrome > 0) {
            int reminder = palindrome % 10;
            reverse = (reverse * 10) + reminder;
            palindrome = palindrome / 10;
        }
        System.out.println(reverse == temp);

    }
}

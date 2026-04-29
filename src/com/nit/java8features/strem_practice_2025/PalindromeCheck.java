package com.nit.java8features.strem_practice_2025;

import java.util.stream.IntStream;

public class PalindromeCheck {
    public static void main(String[] args) {
        String str="madam";
        final boolean isPalindrome = IntStream.range(0, str.length() / 2)
                .allMatch(i -> str.charAt(i) == str.charAt(str.length() - 1 - i));
        System.out.println(isPalindrome);
    }

}

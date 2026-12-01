package com.smart_intelectual;

import java.util.Arrays;

public class CheckAnagram {
    public static void main(String[] args) {
        String str1="CARE";
        String str2="RACE";
        final char[] charArray1 = str1.toCharArray();
        final char[] charArray2 = str2.toCharArray();

        Arrays.sort(charArray1);
        Arrays.sort(charArray2);
        final boolean equals = Arrays.equals(charArray1, charArray2);
        System.out.println("Two Strings Are Equal Or Not?"+ equals);
    }
}

package com.nit.practice_2025_All;


import java.util.*;

public class StringLengthEqual {

    public static void main(String[] args) {

        List<String> list = Arrays.asList("abc", "ghi", "lkg");

        final int length = list.get(0).length();
        final boolean allMatch = list.stream().allMatch(s -> s.length() == length);
        System.out.println(allMatch);
    }
}


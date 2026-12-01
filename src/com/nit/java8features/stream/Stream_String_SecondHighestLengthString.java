package com.nit.java8features.stream;

import java.util.Arrays;
import java.util.Comparator;

public class Stream_String_SecondHighestLengthString {

    public static void main(String[] args) {

        String str = "Iam Learning Stream API In Java";

        final String s = Arrays.stream(str.split(" ")).sorted(Comparator.comparing(String::length).reversed()).skip(1).findFirst().get();
        System.out.println(s);
    }

}

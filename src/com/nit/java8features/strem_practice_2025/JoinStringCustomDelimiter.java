package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.stream.Collectors;

public class JoinStringCustomDelimiter {
    public static void main(String[] args) {
        List<String> str= List.of("apple","banana","mango");
        final String collect = str.stream().collect(Collectors.joining(",", "[", "]"));
        System.out.println(collect);
    }
}

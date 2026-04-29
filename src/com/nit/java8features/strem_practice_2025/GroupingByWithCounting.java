package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupingByWithCounting {
    public static void main(String[] args) {
        final List<String> a = List.of("a", "bb", "c", "dd");
        final Map<Integer, Long> collect = a.stream().collect(Collectors.groupingBy(String::length, Collectors.counting()));
        System.out.println(collect);

    }
}

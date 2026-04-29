package com.nit.java8features.strem_practice_2025;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortLengthDescendingOrder {
    public static void main(String[] args) {
        final List<String> list = List.of("a", "bbb", "cc");//bbb cc a
        List<String> result = list.stream()
                .sorted(Comparator.comparingInt(String::length).reversed())
                .collect(Collectors.toList());

        System.out.println(result);

    }
}

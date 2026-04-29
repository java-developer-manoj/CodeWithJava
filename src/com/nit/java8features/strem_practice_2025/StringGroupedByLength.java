package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StringGroupedByLength {
    public static void main(String[] args) {
        List<String> words = List.of("one", "two", "three", "four");

        Map<Integer, List<String>> result =
                words.stream()
                        .collect(Collectors.groupingBy(String::length));
        System.out.println(result);

    }
}

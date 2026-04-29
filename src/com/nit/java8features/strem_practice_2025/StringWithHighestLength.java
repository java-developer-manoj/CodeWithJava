package com.nit.java8features.strem_practice_2025;

import java.util.*;
import java.util.stream.Collectors;

public class StringWithHighestLength {
    public static void main(String[] args) {
        List<String> words = List.of("one", "two", "three", "four");
        final Optional<Map.Entry<String, Integer>> first = words.stream().collect(Collectors.toMap(s -> s, String::length))
                .entrySet().stream().sorted((a, b) -> b.getValue() - a.getValue()).findFirst();
        System.out.println(first.get().getKey());

        final Optional<String> first1 = words.stream().sorted(Comparator.comparing(String::length).reversed()).findFirst();
        System.out.println(first1.get());

    }
}

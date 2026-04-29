package com.nit.java8features.strem_practice_2025;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class LongestString {
    public static void main(String[] args) {
        final List<String> string = List.of("java", "streams", "api", "learning");
        final Optional<String> max = string.stream().max(Comparator.comparing(String::length));
        System.out.println(max.get());
    }
}

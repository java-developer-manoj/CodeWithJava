package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MapElementToLength {
    public static void main(String[] args) {
        List<String> str = List.of("java", "spring","spring");

        Map<String, Integer> collect =
                str.stream().collect(
                        Collectors.toMap(
                                word -> word,
                                String::length,
                                (existing, duplicate) -> existing
                        )
                );

        System.out.println(collect);


    }
}

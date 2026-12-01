package com.nit.java8features.stream_practice_2026;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class LongestString {
    public static void main(String[] args) {
        final List<String> stringList = List.of("java", "springboot", "microservices", "api");
        final String s = stringList.stream().max(Comparator.comparing(String::length)).orElse("");
        System.out.println(s);
    }
}

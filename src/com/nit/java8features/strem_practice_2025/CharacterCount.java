package com.nit.java8features.strem_practice_2025;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class CharacterCount {
    public static void main(String[] args) {
        String str="Java";
        final String[] split = str.split("");
        final Map<String, Long> collect = Arrays.stream(split).collect(Collectors.groupingBy(s -> s, LinkedHashMap::new, Collectors.counting()));
        System.out.println(collect);

    }
}

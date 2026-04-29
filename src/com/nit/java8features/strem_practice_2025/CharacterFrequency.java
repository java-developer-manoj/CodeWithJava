package com.nit.java8features.strem_practice_2025;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CharacterFrequency {
    public static void main(String[] args) {
        String str="java";
        String[] split = str.split("");
        Map<String, Long> collect = Arrays.stream(split).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()));
        System.out.println(collect);
    }
}

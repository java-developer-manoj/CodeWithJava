package com.nit.java8features.strem_practice_2025;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMapOnStrings {
    public static void main(String[] args) {
        List<String>  list= List.of("ab", "cd");
        final List<String> collect = list.stream().flatMap(l -> Arrays.stream(l.split(""))).collect(Collectors.toList());
        System.out.println(collect);
    }
}

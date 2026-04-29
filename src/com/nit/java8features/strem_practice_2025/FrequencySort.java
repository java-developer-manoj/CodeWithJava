package com.nit.java8features.strem_practice_2025;

import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencySort {
    public static void main(String[] args) {
        final String string = "programming";

        final String collect = string.chars().mapToObj(s -> (char) s)
                .collect(Collectors.groupingBy(Function.identity(),
                        LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().
                sorted((a,b)-> Math.toIntExact(b.getValue() - a.getValue())).
                map(s -> String.valueOf(s.getKey()).repeat
                        (Math.toIntExact(s.getValue()))).collect(Collectors.joining());
        System.out.println(collect);


    }
}

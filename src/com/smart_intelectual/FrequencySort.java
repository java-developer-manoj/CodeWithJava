package com.smart_intelectual;


import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;


public class FrequencySort {
    public static void main(String[] args) {
        String str = "programming";
        final String[] split = str.split("");
        final LinkedHashMap<String, Long> collect = Arrays.stream(split).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        final String collect1 = collect.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .map(e -> e.getKey().repeat(e.getValue().intValue())).collect(Collectors.joining(" "));
        System.out.println(collect1);
    }
}


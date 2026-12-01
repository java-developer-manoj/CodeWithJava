package com.nit.java8features.stream_practice_2026;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MaxOccurringCharacterWithCount {
    public static void main(String[] args) {
        String s="success";
        final String[] split = s.split("");

        final Map.Entry<String, Long> stringLongEntry = Arrays.stream(split).collect(Collectors.groupingBy(
                        Function.identity(), Collectors.counting()))
                .entrySet().stream().max(Map.Entry.comparingByValue()).get();
        System.out.println(stringLongEntry);

    }
}

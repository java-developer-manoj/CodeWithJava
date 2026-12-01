package com.nit.java8features.stream_practice_2026;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        String str = "swiss";
        final String[] split = str.split("");
        final String s = Arrays.stream(split).collect(Collectors.groupingBy(
                        Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(ss -> ss.getValue() == 1).map(Map.Entry::getKey).
                findFirst().get();
        System.out.println(s);
    }
}

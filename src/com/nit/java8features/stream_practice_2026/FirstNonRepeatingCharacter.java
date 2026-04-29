package com.nit.java8features.stream_practice_2026;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        String str="swiss";
        final String[] split = str.split("");
        final String key = Arrays.stream(split).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting())).entrySet().stream().filter(c -> c.getValue() == 1).findFirst().get().getKey();
        System.out.println(key);
    }
}

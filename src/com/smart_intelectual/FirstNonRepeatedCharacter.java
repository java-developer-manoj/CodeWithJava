package com.smart_intelectual;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatedCharacter {

    public static void main(String[] args) {

        String str = "swiss";

        final String[] split = str.split("");
        final String key = Arrays.stream(split).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting())).entrySet().stream()
                .filter(s -> s.getValue() == 1).findFirst().get().getKey();

        System.out.println(key);
    }
}


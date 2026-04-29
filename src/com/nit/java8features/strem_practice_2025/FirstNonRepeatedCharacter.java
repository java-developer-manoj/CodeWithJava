package com.nit.java8features.strem_practice_2025;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatedCharacter {
    public static void main(String[] args) {
        String str = "aabbycddee";
        final String s = Arrays.stream(str.split("")).
                collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,
                        Collectors.counting())).entrySet().stream().min(Map.Entry.comparingByValue()).map(Map.Entry::getKey).get();
        System.out.println(s);
    }
}

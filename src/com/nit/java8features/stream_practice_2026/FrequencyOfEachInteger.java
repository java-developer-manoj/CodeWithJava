package com.nit.java8features.stream_practice_2026;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyOfEachInteger {
    public static void main(String[] args) {

        final List<String> fruitsList = List.of("apple", "banana", "apple", "orange", "banana", "apple");
        final LinkedHashMap<String, Long> collect = fruitsList.stream().collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        System.out.println(collect);

    }
}

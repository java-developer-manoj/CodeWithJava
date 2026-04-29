package com.nit.java8features.stream_practice_2026;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FlattenGroupCount {
    public static void main(String[] args) {
        final List<String> list1 = List.of("apple", "banana");
        final List<String> list2 = List.of("apple");
        final List<String> list3 = List.of("banana", "orange");
        final List<List<String>> list = List.of(list1, list2, list3);
        final LinkedHashMap<String, Long> collect = list.stream().flatMap(f -> f.stream()).collect(Collectors.groupingBy(
                Function.identity(), LinkedHashMap::new, Collectors.counting()));
        System.out.println(collect);
    }
}

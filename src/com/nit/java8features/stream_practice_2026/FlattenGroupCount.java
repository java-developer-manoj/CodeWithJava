package com.nit.java8features.stream_practice_2026;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FlattenGroupCount {
    public static void main(String[] args) {
        final List<String> list1 = List.of("apple", "banana");
        final List<String> list2 = List.of("apple");
        final List<String> list3 = List.of("banana", "orange");
        final List<List<String>> list = List.of(list1, list2, list3);

        final Map<String, Long> collect = list.stream().flatMap(Collection::stream).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(collect);

    }
}

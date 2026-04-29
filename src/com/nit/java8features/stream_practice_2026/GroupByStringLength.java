package com.nit.java8features.stream_practice_2026;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupByStringLength {
    public static void main(String[] args) {
        final List<String> stringList = List.of("a", "bb", "ccc", "dd", "a");
        final Map<Integer, List<String>> collect = stringList.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(collect);
    }
}

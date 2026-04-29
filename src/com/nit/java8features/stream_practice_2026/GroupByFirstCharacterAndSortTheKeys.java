package com.nit.java8features.stream_practice_2026;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupByFirstCharacterAndSortTheKeys {
    public static void main(String[] args) {
        final List<String> stringList = List.of("banana", "apple", "cherry");

        final Map<Character, List<String>> collect = stringList.stream().collect(Collectors.groupingBy(a -> a.charAt(0)));
        System.out.println(collect);
    }
}

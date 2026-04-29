package com.nit.java8features.stream_practice_2026;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindDuplicates {
    public static void main(String[] args) {
        final List<Integer> integerList = List.of(1, 2, 3, 2, 4, 5, 1, 6);

        final List<Integer> collect = integerList.stream().collect(Collectors.
                        groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(a -> a.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toList());
        System.out.println(collect);
    }
}

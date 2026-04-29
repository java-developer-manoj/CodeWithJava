package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MostFrequentElement {
    public static void main(String[] args) {
        List<Integer> integers = List.of(1, 2, 2, 3, 3, 3, 4,4,4,4,4);
        final List<Map.Entry<Integer, Long>> collect = integers.stream().collect(Collectors.groupingBy(
                        Function.identity(), Collectors.counting()))
                .entrySet().stream().sorted((a, b)
                        -> b.getValue().compareTo(a.getValue())).toList();
        System.out.println(collect.get(0).getKey());



        Integer mostFrequent =
                integers.stream()
                        .collect(Collectors.groupingBy(
                                Function.identity(), Collectors.counting()))
                        .entrySet().stream()
                        .max(Map.Entry.comparingByValue())
                        .get()
                        .getKey();

        System.out.println(mostFrequent); // 4

    }
}

package com.nit.java8features.stream_practice_2026;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class SecondHighestNumberFromTheList {
    public static void main(String[] args) {
        final List<Integer> integerList = List.of(10000, 20000, 30000, 40000, 50000);
        final List<Integer> collect = integerList.stream().sorted(Comparator.reverseOrder()).skip(1).limit(1).toList();
        System.out.println(collect);
    }
}

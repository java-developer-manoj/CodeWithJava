package com.nit.java8features.stream_practice_2026;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EvenOddPartition {
    public static void main(String[] args) {
        final List<Integer> integerList = List.of(1, 2, 3, 4, 5, 6, 7, 8);
        final Map<Boolean, List<Integer>> collect = integerList.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 != 0));
        System.out.println(collect);
    }
}

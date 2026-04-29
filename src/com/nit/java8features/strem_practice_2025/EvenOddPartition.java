package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EvenOddPartition {
    public static void main(String[] args) {
        List<Integer> integers = List.of(1, 2, 3, 4, 5);

        Map<Boolean, List<Integer>> collect = integers.stream().collect(Collectors.groupingBy(n -> n % 2 == 0));
        System.out.println(collect);
    }
}

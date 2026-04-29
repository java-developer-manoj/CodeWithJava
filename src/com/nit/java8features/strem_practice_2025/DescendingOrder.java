package com.nit.java8features.strem_practice_2025;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class DescendingOrder {
    public static void main(String[] args) {
        List<Integer> integers = List.of(5, 1, 9, 3);
        List<Integer> collect = integers.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(collect);
    }
}

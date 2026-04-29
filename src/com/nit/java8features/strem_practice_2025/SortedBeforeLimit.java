package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.stream.Stream;

public class SortedBeforeLimit {
    public static void main(String[] args) {
        List<Integer> integers = List.of(7, 3, 9, 1, 5);
        Stream<Integer> limit = integers.stream().sorted().limit(3);
        System.out.println(limit.toList());
    }
}

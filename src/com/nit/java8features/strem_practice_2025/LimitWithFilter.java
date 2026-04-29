package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.stream.Collectors;

public class LimitWithFilter {
    public static void main(String[] args) {
         List<Integer> integers = List.of(1, 2, 3, 4, 5, 6);
        final List<Integer> collect = integers.stream().limit(3).
                filter(n -> n % 2 == 0).collect(Collectors.toList());
        System.out.println(collect);
    }
}

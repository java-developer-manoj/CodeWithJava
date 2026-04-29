package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.stream.Collectors;

public class LimitBeforeSort {

    public static void main(String[] args) {
        List<Integer> integers = List.of(7, 3, 9, 1, 5);
        List<Integer> collect = integers.stream().limit(3).sorted().collect(Collectors.toList());
        System.out.println(collect);

    }
}

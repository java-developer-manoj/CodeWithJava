package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicates {
    public static void main(String[] args) {
        List<Integer> integers = List.of(1, 1, 2, 2, 3);
        List<Integer> collect = integers.stream().distinct().collect(Collectors.toList());
        System.out.println(collect);
    }
}

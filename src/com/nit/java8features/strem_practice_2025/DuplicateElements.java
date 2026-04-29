package com.nit.java8features.strem_practice_2025;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class DuplicateElements {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 2, 4, 3, 5);
        final List<Integer> collect = numbers.stream().filter(i -> Collections.frequency(numbers, i) > 1).distinct().collect(Collectors.toList());
        System.out.println(collect);
    }
}

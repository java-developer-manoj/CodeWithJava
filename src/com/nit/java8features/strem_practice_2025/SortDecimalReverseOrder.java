package com.nit.java8features.strem_practice_2025;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortDecimalReverseOrder {
    public static void main(String[] args) {

        List<Double> numbers = List.of(1.29, 2.34, 1.2, 5.4, 2.7, 3.9, 6.9);
        final List<Double> collect = numbers.stream().sorted(Comparator.
                reverseOrder()).collect(Collectors.toList());
        System.out.println(collect);

    }
}

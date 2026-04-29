package com.nit.java8features.strem_practice_2025;

import java.util.List;

public class NthSmallestElement {
    public static void main(String[] args) {

        final List<Integer> integers = List.of(2, 8, 4, 1, 3, 7, 6, 5, 9);
       int nthElement=2;
        integers.stream()
                .sorted()
                .skip(nthElement-1)
                .findFirst().ifPresent(System.out::println);


    }
}

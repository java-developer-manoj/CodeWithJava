package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.Optional;

public class MultiplicationOfFirstTwoNumbers {
    public static void main(String[] args) {

        final List<Integer> integerList = List.of(3, 5, 2, 1, 2, 8, 7);
        final Optional<Integer> reduce = integerList.stream().limit(2).reduce((a, b) -> a * b);
        System.out.println(reduce.get());
    }
}

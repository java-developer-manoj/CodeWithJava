package com.nit.java8features.strem_practice_2025;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class SecondHighestNumber {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(10, 20, 30, 40);
        Optional<Integer> first = numbers.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst();
        System.out.println(first.get());

    }
}

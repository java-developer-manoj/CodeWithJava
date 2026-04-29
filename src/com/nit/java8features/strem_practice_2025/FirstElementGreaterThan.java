package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.Optional;

public class FirstElementGreaterThan {
    public static void main(String[] args) {
        List<Integer> integers = List.of(5, 8, 12, 20);
        Optional<Integer> first = integers.stream().filter(n -> n > 10).findFirst();
        System.out.println(first.get());
    }
}

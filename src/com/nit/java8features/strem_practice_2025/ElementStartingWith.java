package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.stream.Collectors;

public class ElementStartingWith {
    public static void main(String[] args) {
        List<Integer> integers = List.of(10, 15, 23, 19, 45);
        final List<Integer> collect = integers.stream().filter(str -> String.valueOf(str).startsWith("1")).collect(Collectors.toList());
        System.out.println(collect);

    }
}

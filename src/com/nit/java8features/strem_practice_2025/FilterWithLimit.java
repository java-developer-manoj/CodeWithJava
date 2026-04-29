package com.nit.java8features.strem_practice_2025;

import java.util.List;

public class FilterWithLimit {
    public static void main(String[] args) {
        final List<Integer> integers = List.of(1, 2, 3, 4, 5, 6);
        final List<Integer> list = integers.stream().filter(n -> n % 2 != 0).limit(3).toList();
        System.out.println(list);
    }
}

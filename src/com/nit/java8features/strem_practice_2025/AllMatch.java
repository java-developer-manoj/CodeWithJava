package com.nit.java8features.strem_practice_2025;

import java.util.List;

public class AllMatch {
    public static void main(String[] args) {
        final List<Integer> integers = List.of(2, 4, 6, 8);
        final boolean b = integers.stream().allMatch(num -> num % 2 == 0);
        System.out.println(b);
    }
}

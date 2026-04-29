package com.nit.java8features.strem_practice_2025;

import java.util.List;

public class AllPositiveCheck {
    public static void main(String[] args) {
        List<Integer> integers = List.of(2, 4, 6, 8);
        boolean allMatch = integers.stream().allMatch(n -> n > 0);
        System.out.println(allMatch);
    }
}

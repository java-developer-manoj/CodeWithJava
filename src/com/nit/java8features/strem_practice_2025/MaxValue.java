package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.OptionalInt;

public class MaxValue {
    public static void main(String[] args) {

        List<Integer> integers = List.of(12, 45, 67, 23);
        final OptionalInt max = integers.stream().mapToInt(Integer::intValue).max();
        System.out.println(max.getAsInt());

    }
}

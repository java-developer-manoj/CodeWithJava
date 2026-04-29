package com.nit.java8features.strem_practice_2025;

import java.util.List;

public class SumOfAllElements {
    public static void main(String[] args) {
        List<Integer> integers = List.of(10, 20, 30);
        Integer reduce = integers.stream().reduce(0, (a, b) -> a + b);
        System.out.println(reduce);
    }
}

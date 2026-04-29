package com.nit.java8features.strem_practice_2025;

import java.util.List;

public class SumOfFirstTwoNumbers {
    public static void main(String[] args) {
        final List<Integer> integerList = List.of(3, 5, 2, 1, 2, 8, 7);
        final int sum = integerList.stream().limit(2).mapToInt(n -> n).sum();
        System.out.println(sum);
    }

}

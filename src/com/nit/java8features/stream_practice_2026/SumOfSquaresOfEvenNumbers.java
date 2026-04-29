package com.nit.java8features.stream_practice_2026;

import java.util.List;

public class SumOfSquaresOfEvenNumbers {
    public static void main(String[] args) {
        final List<Integer> integerList = List.of(1, 2, 3, 4, 5);
        final int sum = integerList.stream().filter(num -> num % 2 == 0).
                map(n -> n * n).mapToInt(Integer::intValue).sum();
        System.out.println(sum);

    }
}

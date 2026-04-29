package com.nit.java8features.strem_practice_2025;

import java.util.List;

public class SumOfSquaresOfEvenNumbers {
    public static void main(String[] args) {
        List<Integer> integers = List.of(1, 2, 3, 4);
        int sum = integers.stream().filter(s -> s % 2 == 0)
                .map(n -> n * n)
                .mapToInt(a -> Integer.valueOf(a)).sum();
        System.out.println(sum);
    }
}

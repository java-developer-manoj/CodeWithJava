package com.nit.java8features.strem_practice_2025;

import java.util.List;

public class SumOfAddNumbers {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(1, 3, 5, 7, 9);
        int sum = numbers.stream().filter(num -> num % 2 != 0).mapToInt(Integer::intValue).sum();
        System.out.println(sum);
    }
}

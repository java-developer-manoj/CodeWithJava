package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.stream.IntStream;

public class IsContainPrime {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(1, 3, 21, 43, 67, 43, 12, 18, 19);
        final List<Integer> list = numbers.stream().filter(IsContainPrime::isPrime).toList();
        System.out.println(list);

    }

    public static boolean isPrime(int num) {
        if (num <= 1) return false;
        return IntStream.rangeClosed(2, (int) Math.sqrt(num)).noneMatch(i -> num % i == 0);
    }

}

package com.nit.java8features.strem_practice_2025;

import java.util.List;

public class CountEvenNumbers {
    public static void main(String[] args) {

        List<Integer> integers = List.of(1, 2, 3, 4, 5, 6);
        long count = integers.stream().filter(n -> n % 2 == 0).count();
        System.out.println(count);
    }
}

package com.nit.java8features.strem_practice_2025;

import java.util.List;

public class SumOfUniqueNumbers {
    public static void main(String[] args) {
        List<Integer> integers = List.of(1,5,2,7,3,2,1, 3,9,8, 4);
        final int sum = integers.stream().distinct().mapToInt(n -> n).sum();
        System.out.println(sum);


    }
}

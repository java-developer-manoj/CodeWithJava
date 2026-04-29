package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmptyStreamReduce {
    public static void main(String[] args) {
        final List<Integer> integerList = List.of(10, 21, 23, 4, 22, 44, 76, 45, 33, 31);

        final Map<Boolean, List<Integer>> collect = integerList.stream().collect(Collectors.groupingBy(n -> n % 2 == 0));
        System.out.println(collect);
    }
}

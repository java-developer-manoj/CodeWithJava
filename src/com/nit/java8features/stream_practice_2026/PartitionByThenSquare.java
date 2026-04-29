package com.nit.java8features.stream_practice_2026;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class PartitionByThenSquare {
    public static void main(String[] args) {
        final List<Integer> list = List.of(10, 15, 20, 25, 30);


        final Map<Boolean, List<Integer>> collect = list.stream().collect(Collectors.groupingBy(num -> num % 2 == 0,
                Collectors.collectingAndThen(
                        Collectors.toList(),
                        nums -> nums.stream().map(n -> n * n).toList()
                )

        ));
        System.out.println(collect);
    }
}

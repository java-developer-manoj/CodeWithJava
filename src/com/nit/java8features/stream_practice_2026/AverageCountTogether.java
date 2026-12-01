package com.nit.java8features.stream_practice_2026;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AverageCountTogether {
    public static void main(String[] args) {
        final List<Integer> integerList = List.of(10, 20, 30, 40);

        final Map<String, ? extends Number> collect = integerList.stream().collect(Collectors.teeing(
                Collectors.counting(), Collectors.averagingInt(Integer::intValue),
                (count, avg) -> Map.of("count", count, "avg", avg)
        ));

        System.out.println(collect);

    }
}

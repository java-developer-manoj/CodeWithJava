package com.nit.java8features.stream_practice_2026;

import java.util.List;
import java.util.stream.Collectors;

public class ConcatTheListOfIntegers {
    public static void main(String[] args) {
        final List<Integer> integerList = List.of(1, 2, 3, 4);

        final String collect = integerList.stream().map(String::valueOf).collect(Collectors.joining());
        System.out.println(collect);
    }
}

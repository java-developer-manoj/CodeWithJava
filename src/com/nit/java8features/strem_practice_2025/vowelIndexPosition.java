package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class vowelIndexPosition {

    public static void main(String[] args) {
        String str = "manojkumarmengani";
        final String[] split = str.split("");
        final List<Integer> integers = IntStream.range(0, str.length()).
                boxed().filter(i -> "aeiouAEIOU".contains(String.valueOf(str.charAt(i)))).toList();
        System.out.println(integers);
    }


}

package com.nit.java8features.strem_practice_2025;

import java.util.*;
import java.util.stream.IntStream;

public class FindMissingNumber {
    public static void main(String[] args) {
        List<Integer> list = List.of(30, 32, 33, 34);
        Set<Integer> set = new HashSet<>(list);

        int min = Collections.min(list);
        int max = Collections.max(list);

        final OptionalInt missing = IntStream.rangeClosed(min, max)
                .filter(i -> !set.contains(i)).findFirst();
        System.out.println(missing.getAsInt());


    }
}

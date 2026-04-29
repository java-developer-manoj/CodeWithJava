package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class vowelIndexPosition {

    public static void main(String[] args) {
        String str = "ganeshkandi";
        final String[] split = str.split("");
        final List<Integer> collect = IntStream.range(0, split.length).
                filter(i -> ".*[aeiouAEIOU].*".contains(split[i])).boxed().collect(Collectors.toList());
        System.out.println(collect);
    }


}

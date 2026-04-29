package com.nit.java8features.strem_practice_2025;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountWords {

    public static void main(String[] args) {

        String str="java is java and stream is powerful";
        final Map<String, Long> collect = Arrays.stream(str.split(" ")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(collect);



    }
}

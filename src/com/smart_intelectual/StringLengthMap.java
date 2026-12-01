package com.smart_intelectual;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StringLengthMap {

    public static void main(String[] args) {

        List<String> strings = Arrays.asList("java", "spring");

        final Map<String, Integer> collect = strings.stream().collect(Collectors.toMap(Function.identity(), String::length));
        System.out.println(collect);
    }
}


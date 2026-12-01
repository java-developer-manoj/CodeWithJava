package com.smart_intelectual;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DuplicateElements {

    public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(1, 2, 3, 2, 4, 3, 5);

        final List<Integer> integers = numbers.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).
                entrySet().stream().filter(num -> num.getValue() > 1).map(Map.Entry::getKey).toList();
        System.out.println(integers);
    }
}


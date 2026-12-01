
package com.smart_intelectual;

import java.util.*;
import java.util.stream.Collectors;

public class NumbersGreaterThanAverage {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 20, 30, 40);

        final double asDouble = numbers.stream().mapToInt(Integer::intValue).average().getAsDouble();

        final List<Integer> collect = numbers.stream().filter(num -> num > asDouble).collect(Collectors.toList());
        System.out.println(collect);
    }
}


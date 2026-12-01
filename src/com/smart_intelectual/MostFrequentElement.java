package com.smart_intelectual;


import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MostFrequentElement {

    public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(1, 2, 2, 3, 3, 3, 4);

        // Write your logic here
        final Integer key = numbers.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet()
                .stream().max(Map.Entry.comparingByValue()).get().getKey();
        System.out.println(key);
    }
}


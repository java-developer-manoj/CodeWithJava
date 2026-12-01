package com.smart_intelectual;


import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatedNumber {

    public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(4, 5, 6, 4, 5, 7);

        final Integer key = numbers.stream().collect(Collectors.
                        groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(n -> n.getValue() == 1).findFirst().get().getKey();
        System.out.println(key);
    }
}


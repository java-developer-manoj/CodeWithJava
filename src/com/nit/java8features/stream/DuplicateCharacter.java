package com.nit.java8features.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DuplicateCharacter {
    public static void main(String[] args) {
        Integer arr[]={1,2,3,3,2,2,3,};
        final List<Integer> list = Arrays.stream(arr).collect(Collectors.
                        groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(s -> s.getValue() > 1).map(Map.Entry::getKey).toList();

        System.out.println(list);
    }
}

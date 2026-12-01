package com.smart_intelectual;

import java.util.*;

public class FlattenNestedList {

    public static void main(String[] args) {

        List<List<Integer>> lists = Arrays.asList(
                Arrays.asList(1, 2),
                Arrays.asList(3, 4),
                Arrays.asList(5)
        );

        final List<Integer> integers = lists.stream().flatMap(s -> s.stream()).toList();
        System.out.println(integers);
    }
}


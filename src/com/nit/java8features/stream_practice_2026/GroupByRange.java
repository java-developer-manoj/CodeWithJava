package com.nit.java8features.stream_practice_2026;

import java.util.*;
import java.util.stream.Collectors;

public class GroupByRange {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1, 3, 4, 5, 10, 11, 19, 21, 23, 29);

        Map<String, List<Integer>> result = list.stream()
                .collect(Collectors.groupingBy(num -> {
                    int start = (num / 10) * 10;
                    int end = start + 10;
                    return start + "-" + end;
                },LinkedHashMap::new,Collectors.toList()));

        System.out.println(result);
    }
}

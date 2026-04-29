package com.nit.java8features.strem_practice_2025;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class FlattenList {
    public static void main(String[] args) {
        List<Integer> ls1 = List.of(1, 2);
        List<Integer> ls2 =List.of(3,4);
        List<Integer> ls3 =List.of(5);

        List<List<Integer>> ls = List.of(ls1, ls2, ls3);
        List<Integer> collect = ls.stream().flatMap(Collection::stream).collect(Collectors.toList());
        System.out.println(collect);

    }
}

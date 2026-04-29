package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.stream.Collectors;

public class IntersectionOfTwoLists {
    public static void main(String[] args) {
        final List<Integer> list1 = List.of(1, 2, 3, 4, 5);
        final List<Integer> list2 = List.of(3, 4, 5,6, 7);

        final List<Integer> collect = list1.stream().filter(list2::contains).collect(Collectors.toList());
        System.out.println(collect);
    }
}

package com.nit.java8features.stream_practice_2026;

import java.util.List;

public class RemoveDuplicatesAndSort {
    public static void main(String[] args) {

        final List<Integer> list = List.of(1, 4, 3, 5, 3, 2, 2, 2, 2, 3, 2, 2, 2, 1, 1, 2, 2, 2, 5, 6, 6, 7, 8, 4, 3, 7, 8);

        final List<Integer> list1 = list.stream().distinct().sorted().toList();
        System.out.println(list1);
    }
}

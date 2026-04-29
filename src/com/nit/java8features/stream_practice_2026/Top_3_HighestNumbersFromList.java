package com.nit.java8features.stream_practice_2026;

import java.util.Comparator;
import java.util.List;

public class Top_3_HighestNumbersFromList {
    public static void main(String[] args) {
        final List<Integer> integerList = List.of(5, 1, 9, 3, 14, 2, 20);
        final List<Integer> list = integerList.stream().sorted(Comparator.reverseOrder()).limit(3).toList();
        System.out.println(list);

    }
}

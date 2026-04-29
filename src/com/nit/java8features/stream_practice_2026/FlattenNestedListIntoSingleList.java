package com.nit.java8features.stream_practice_2026;

import java.util.Collection;
import java.util.List;

public class FlattenNestedListIntoSingleList {
    public static void main(String[] args) {
        final List<Integer> list1 = List.of(1, 2, 3);
        final List<Integer> list2 = List.of(4,5);
        final List<Integer> list3 = List.of(6,7,8);
        final List<List<Integer>> list = List.of(list1, list2, list3);

        final List<Integer> nestedList = list.stream().flatMap(Collection::stream).toList();
        System.out.println(nestedList);
    }
}

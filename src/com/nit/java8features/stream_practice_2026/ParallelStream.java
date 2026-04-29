package com.nit.java8features.stream_practice_2026;

import java.util.List;

public class ParallelStream {
    public static void main(String[] args) {

        final List<Integer> integerList = List.of(1, 2, 3, 4, 5);
        final List<Integer> list = integerList.parallelStream().toList();
        System.out.println(list);

    }

}

package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.Optional;

public class ParallelStream {
    public static void main(String[] args) {

        List<Integer> integers = List.of(1, 2, 3, 4, 5);
        Optional<Integer> any = integers.parallelStream().findAny();
        System.out.println(any.get());
    }
}

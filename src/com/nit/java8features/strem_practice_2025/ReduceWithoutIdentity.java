package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.Optional;

public class ReduceWithoutIdentity {
    public static void main(String[] args) {
        final List<Integer> integers = List.of(10, 20, 30);
        final Optional<Integer> reduce = integers.stream().reduce(Integer::sum);
        System.out.println(reduce.get());

    }
}

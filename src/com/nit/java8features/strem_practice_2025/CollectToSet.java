package com.nit.java8features.strem_practice_2025;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class CollectToSet {
    public static void main(String[] args) {
         List<Integer> integers = List.of(1, 2, 2, 3);
         Set<Integer> collect = new HashSet<>(integers);
        System.out.println(collect);
    }
}

package com.nit.java8features.strem_practice_2025;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class RemoveNulls {
    public static void main(String[] args) {

        List<String> a = new ArrayList<>();
        a.add("a");
        a.add(null);
        a.add("b");
        a.add(null);
        a.add("c");
        List<String> collect = a.stream().filter(Objects::nonNull).collect(Collectors.toList());

        System.out.println(collect);

    }
}

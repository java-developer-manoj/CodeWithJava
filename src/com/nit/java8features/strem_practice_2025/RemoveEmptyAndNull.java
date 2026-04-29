package com.nit.java8features.strem_practice_2025;

import java.util.ArrayList;
import java.util.List;

public class RemoveEmptyAndNull {
    public static void main(String[] args) {
        final List<String> strings = new ArrayList<>();
        strings.add("java");
        strings.add("");
        strings.add(null);
        strings.add("stream");
        final List<String> list = strings.stream().filter(s -> s != null && s != "").toList();
        System.out.println(list);
    }
}

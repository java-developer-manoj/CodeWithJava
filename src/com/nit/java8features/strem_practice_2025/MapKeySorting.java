package com.nit.java8features.strem_practice_2025;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MapKeySorting {
    public static void main(String[] args) {

        Map<String,Integer> map=new HashMap<>();
        map.put("b",2);
        map.put("a",1);
        map.put("c",3);

        final List<Map.Entry<String, Integer>> collect = map.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toList());
        System.out.println(collect);

    }
}

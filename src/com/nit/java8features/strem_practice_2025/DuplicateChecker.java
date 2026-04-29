package com.nit.java8features.strem_practice_2025;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DuplicateChecker {

    public static void main(String[] args) {

        final List<Integer> integerList = List.of(1,2, 3, 45, 6, 5, 4);
        Set<Integer> set=new HashSet<>();

        final boolean b = integerList.stream().allMatch(set::add);
        System.out.println("List Contain Duplicate Elements :"+!b);


        final long count = integerList.stream().distinct().count();
        if(count!=integerList.size())
            System.out.println("List Contain Duplicate Elements :"+(count!=integerList.size()));
    }
}

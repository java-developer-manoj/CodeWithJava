package com.nit.java8features.stream_practice_2026;

import java.util.List;

public class FindAnyMatchCondition {
    public static void main(String[] args) {
        final List<Integer> integerList = List.of(10, 20, 30, 40, 50);
        int greaterThanValue=25;
        final boolean condition = integerList.stream().anyMatch(num -> num > greaterThanValue);
        System.out.println(condition);
    }
}

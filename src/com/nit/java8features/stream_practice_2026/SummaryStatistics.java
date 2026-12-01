package com.nit.java8features.stream_practice_2026;

import java.util.IntSummaryStatistics;
import java.util.List;

public class SummaryStatistics {
    public static void main(String[] args) {
        final List<Integer> integerList = List.of(10, 20, 30);
        final IntSummaryStatistics intSummaryStatistics = integerList.stream().mapToInt(Integer::intValue).summaryStatistics();

    }
}

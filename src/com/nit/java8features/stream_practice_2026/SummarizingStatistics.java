package com.nit.java8features.stream_practice_2026;

import java.util.IntSummaryStatistics;
import java.util.List;

public class SummarizingStatistics {
    public static void main(String[] args) {
        final List<Integer> integerList = List.of(10, 20, 30);
        integerList.stream().mapToInt(Integer::intValue).summaryStatistics();
    }
}

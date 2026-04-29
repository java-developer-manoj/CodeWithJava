package com.nit.java8features.strem_practice_2025;

import java.util.IntSummaryStatistics;
import java.util.List;

public class MaxMinSumAverageCountSingleMethod {
    public static void main(String[] args) {
        List<Integer> integers = List.of(10, 15, 23, 19, 45,13,32,45,65,48);
        final IntSummaryStatistics statistics = integers.stream().mapToInt(s -> s).summaryStatistics();
        System.out.println("Min :"+statistics.getMin()+", Max :"+statistics.getMax() +", Sum :"+statistics.getSum()+", Average :"+statistics.getAverage()+", Count :"+statistics.getCount());

    }
}

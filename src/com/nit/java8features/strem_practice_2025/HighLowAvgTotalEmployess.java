package com.nit.java8features.strem_practice_2025;


import java.util.Arrays;
import java.util.DoubleSummaryStatistics;
import java.util.List;

record Employe(String name, Double Salary) {

}
public class HighLowAvgTotalEmployess {
    public static void main(String[] args) {

        List<Employe> list = Arrays.asList(
                new Employe("A", 50000.0),
                new Employe("B", 100000.0),
                new Employe("C", 75000.0)
        );

        final DoubleSummaryStatistics doubleSummaryStatistics = list.stream().mapToDouble(Employe::Salary).summaryStatistics();

        System.out.println(doubleSummaryStatistics);


    }

}

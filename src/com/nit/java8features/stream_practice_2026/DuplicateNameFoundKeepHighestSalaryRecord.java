package com.nit.java8features.stream_practice_2026;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DuplicateNameFoundKeepHighestSalaryRecord {
    public static void main(String[] args) {
        List<Employee> employeeList= List.of(
                new Employee("Manoj","IT",10000),
                new Employee("Nithin","IT",20000),
                new Employee("Venkatesh","HR",15000),
                new Employee("Raj","HR",25000),
                new Employee("Manoj","HR",30000)
        );

        final Map<String, Double> collect = employeeList.stream().collect(Collectors.toMap(
                Employee::getName,
                Employee::getSalary,
               Math::max
        ));
        System.out.println(collect);

    }
}

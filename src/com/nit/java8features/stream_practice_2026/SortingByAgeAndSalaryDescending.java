package com.nit.java8features.stream_practice_2026;

import java.util.Comparator;
import java.util.List;

public class SortingByAgeAndSalaryDescending {
    public static void main(String[] args) {
        final List<Employee> employeesList= List.of(
                new Employee("A", 30, 20000),
                new Employee("B", 30, 30000),
                new Employee("C", 25, 40000)
        );

        final List<String> list = employeesList.stream().sorted(Comparator.comparing(Employee::getAge).thenComparing(Employee::getSalary).reversed()).map(Employee::getName).toList();
        System.out.println(list);
    }
}

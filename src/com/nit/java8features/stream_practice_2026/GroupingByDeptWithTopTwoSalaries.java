package com.nit.java8features.stream_practice_2026;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupingByDeptWithTopTwoSalaries {
    public static void main(String[] args) {
        List<Employee> employeeList= List.of(
                new Employee("Manoj","IT",40000,"Male"),
                new Employee("Bavvulu","IT",35000,"Female"),
                new Employee("Nithin","HR",50000,"Male"),
                new Employee("Maggy","HR",40000,"Female"),
                new Employee("Ajay","IT",20000,"Male"),
                new Employee("Puppy","HR",30000,"Female")
        );

        final Map<String, List<String>> collect = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment,
                Collectors.collectingAndThen(
                Collectors.toList(),
                employees -> employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).limit(2).map(Employee::getName).toList()

        )));
        System.out.println(collect);
    }
}

package com.nit.java8features.stream_practice_2026;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortedByNameAndSalary {
    public static void main(String[] args) {
        List<Employee> employeeList= List.of(
                new Employee("Manoj","IT",10000),
                new Employee("Nithin","IT",20000),
                new Employee("Venkatesh","HR",15000),
                new Employee("Manoj","IT",25000),
                new Employee("Ajay","HR",30000)
        );
        employeeList.stream().sorted(Comparator.comparing(Employee::getName).
                thenComparing(Employee::getSalary)).forEach(e-> System.out.println(e.getName()+"-"+e.getSalary()));


    }
}

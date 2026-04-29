package com.nit.java8features.strem_practice_2025;

import java.util.*;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Employeeee{
    String name;
    String dept;
    int salary;

    public Employeeee(String name, String dept, int salary) {
        this.name = name;
        this.dept = dept;
        this.salary = salary;
    }

    public Employeeee() {

    }

    public String getName() {
        return name;
    }

    public String getDept() {
        return dept;
    }

    public int getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employeeee{" + "name='" + name + '\'' + ", dept='" + dept + '\'' + ", salary=" + salary + '}';
    }


}

public class Highest_Two_SalaryByDepartment {
    public static void main(String[] args) {

        List<Employeeee> list = Arrays.asList(
                new Employeeee("A", "IT", 90000),
                new Employeeee("B", "IT", 80000),
                new Employeeee("C", "IT", 700000),
                new Employeeee("D", "HR", 600000),
                new Employeeee("E", "HR", 500000),
                new Employeeee("F", "HR", 40000)
        );

        /**
         * Highest_Two_SalaryByDepartment
         */

        final Map<String, List<Employeeee>> collect = list.stream().collect(Collectors.groupingBy(Employeeee::getDept,
                Collectors.collectingAndThen(
                        Collectors.toList(),
                        employeeees ->
                                employeeees.stream().
                                sorted(Comparator.comparing(Employeeee::getSalary)
                                        .reversed()).limit(2).collect(Collectors.toList()))
        ));

        System.out.println(collect);

        /**
         * Count Employees for each department
         */

        final Map<String, Long> collect1 = list.stream().collect(Collectors.groupingBy(Employeeee::getDept, Collectors.counting()));
        System.out.println(collect1);

        /**
         * Convert List to Map with key as length of string and value as string itself
         */
        List<String> stringList = Arrays.asList("a", "bb", "ccc", "dd", "eeee", "fff");

        final Map<Integer, String> collect2 = stringList.stream().collect(Collectors.toMap(
                String::length,
               s->s,
                (original,duplicate) -> original));

        System.out.println(collect2);


        /**
         * Find Department With Highest Average Salary
         */

        String key =
                list.stream()
                        .collect(Collectors.groupingBy(
                                Employeeee::getDept,
                                Collectors.averagingDouble(Employeeee::getSalary)
                        ))
                        .entrySet()
                        .stream()
                        .max(Map.Entry.comparingByValue())
                        .map(Map.Entry::getKey)
                        .orElse(null);
        System.out.println(key);



        List<Employeeee> employees = Arrays.asList(
                new Employeeee("A", "IT", 90000),
                new Employeeee("B", "IT", 80000),
                new Employeeee("C", "HR", 70000),
                new Employeeee("D", "HR", 60000),
                new Employeeee("E", "Finance", 150000)
        );

        /**
         *  Department With Highest Total Salary
         */
        final String totalSalary =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                Employeeee::getDept,
                                Collectors.summingDouble(Employeeee::getSalary)
                        )).entrySet()
                        .stream()
                        .max(Map.Entry.comparingByValue())
                        .map(Map.Entry::getKey)
                        .get();
        System.out.println(totalSalary);


        /**
         * Employees Earning Above Department Average
         * Input
         */

        List<Employeeee> employeeeesSalary = Arrays.asList(
                new Employeeee("A", "IT", 100000),
                new Employeeee("B", "IT", 60000),
                new Employeeee("C", "IT", 80000),
                new Employeeee("D", "HR", 90000),
                new Employeeee("E", "HR", 70000)
        );



        final Map<String, Double>  averageSalaryByDept = employeeeesSalary.stream()
                .collect(Collectors.groupingBy(
                        Employeeee::getDept, Collectors.averagingDouble(Employeeee::getSalary)

                ));

        final List<String> employeesEarningAboveDepartmentAverage = employeeeesSalary.stream().filter(e ->
                        e.getSalary() > averageSalaryByDept.get(e.dept)).
                map(Employeeee::getName).collect(Collectors.toList());

        System.out.println(employeesEarningAboveDepartmentAverage);


    }
}

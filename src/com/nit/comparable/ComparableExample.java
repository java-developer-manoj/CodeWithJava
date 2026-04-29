package com.nit.comparable;

import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class Employee implements Comparable<Employee> {
    int empId;
    String empName;

    public Employee(int empId, String empName) {
        this.empId = empId;
        this.empName = empName;
    }

    @Override
    public int compareTo(@NotNull Employee o) {
        return Integer.compare(this.empId, o.empId);
    }


    @Override
    public String toString() {
        return "Employee{" +
                "empId=" + empId +
                ", empName='" + empName + '\'' +
                '}';
    }
}


public class ComparableExample {
    public static void main(String[] args) {
        final List<Employee> employees = Arrays.asList(new Employee(1, "Manoj"),
                new Employee(5, "Nithin"),
                new Employee(2, "Venky"),
                new Employee(6, "Raju"),
                new Employee(4, "Ajay"),
                new Employee(3, "Kittu"));

        Collections.sort(employees);
        System.out.println(employees);


    }
}

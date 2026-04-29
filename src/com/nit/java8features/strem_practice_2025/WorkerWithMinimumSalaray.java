package com.nit.java8features.strem_practice_2025;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class Worker{
    String name;
    int salary;

    public Worker(String name,  int salary) {
        this.name = name;

        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Worker{" + "name='" + name + '\'' + ", salary=" + salary + '}';
    }

}


public class WorkerWithMinimumSalaray {


    public static void main(String[] args) {
        List<Worker> workers = Arrays.asList(
                new Worker("Manoj", 50000),
                new Worker("Nithin", 40000),
                new Worker("Venkatesh", 30000),
                new Worker("Rajkumar", 20000) );

        final Worker workerWithLowestSalary = workers.stream().min(Comparator.comparing(Worker::getSalary)).orElseGet(() -> new Worker("No Worker", 0));
        System.out.println(workerWithLowestSalary);

    }
}
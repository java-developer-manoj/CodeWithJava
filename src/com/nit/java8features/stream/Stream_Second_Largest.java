package com.nit.java8features.stream;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

record Employeee(String name, Double salary)
        implements Comparable<Employeee> {

    @Override
    public int compareTo(Employeee o) {
        return this.salary.compareTo(o.salary);
    }
}



public class Stream_Second_Largest {

    public static void main(String[] args) {

        Employeee e1 = new Employeee("Manoj", 50000.0);
        Employeee e2 = new Employeee("Saraswathi", 70000.0);
        Employeee e3 = new Employeee("Nirbhai", 60000.0);
        Employeee e4 = new Employeee("Anil", 54000.0);
        Employeee e5 = new Employeee("Jay", 51000.0);
        List<Employeee> list = List.of(e1, e2, e3, e4, e5);


        final Optional<Employeee> secondHighest = list.stream()
                .sorted(Comparator.comparing(Employeee::salary))
                .skip(1)
                .findFirst();

       secondHighest.ifPresent(System.out::println);



    }

}

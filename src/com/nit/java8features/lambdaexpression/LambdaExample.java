package com.nit.java8features.lambdaexpression;

import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class LambdaExample {

    public static void main(String[] args) {

       Runnable r=()-> System.out.println("Runnable Interface...");
       r.run();

       Predicate<Integer> predicate=(num)->num%2==0;
        final boolean test = predicate.test(10);
        System.out.println(test);

        Consumer<String> consumer= System.out::println;
        consumer.accept("Manoj");

        Function<String,Integer> function= String::length;
        final Integer ss = function.apply("Nithin");
        System.out.println(ss);

        Supplier<Integer> supplier=()->10;
        final Integer i = supplier.get();
        System.out.println(i);

    }
}

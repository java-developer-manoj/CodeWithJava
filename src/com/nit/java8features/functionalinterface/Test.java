package com.nit.java8features.functionalinterface;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Test {
    public static void main(String[] args) {
        Predicate<Integer> predicate= a -> {
          if(a>10)
            return  true;
          else
              return false;
        };

        System.out.println("Value is GreaterThan : "+ predicate.test(12));

        Consumer<String> consumer= System.out::println;
        consumer.accept("Varma");

        Function<Integer,String > function=(num)->
        {
            if(num==1) return "one";
            else return "other";
        };

        System.out.println(function.apply(20));


        Supplier<String> supplier=()->"Enjoy Pandago";
        System.out.println( supplier.get());



    }
}

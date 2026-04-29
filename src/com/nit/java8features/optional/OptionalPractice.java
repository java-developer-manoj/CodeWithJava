package com.nit.java8features.optional;

import java.util.Optional;

public class OptionalPractice {
    public static void main(String[] args) {

        final Optional<Object> empty = Optional.empty();//it will create empty Optional object

        if(empty.isPresent())//it will check optional is empty or not
            System.out.println("is present");
        else
            System.out.println("not present");

        final Optional<Integer> i = Optional.of(123);//it will add value of T type and create optional object
        i.ifPresent(System.out::println);

        final Integer i1 = i.orElse(0);//if no value present in optional ,we can set default value
        System.out.println(i1);

        final Integer i2 = i.orElseGet(()->0);//but it will take supplier
        System.out.println(i2);

        try {
            final Optional<Integer> empty1 = Optional.empty();
            final Integer integer = empty1.orElseThrow(() -> new RuntimeException("Or Else Throw Exception"));
            System.out.println(integer);
        }
        catch (RuntimeException r)
        {
            System.out.println(r.getMessage());
        }

        final Optional<String> str = Optional.of("Manoj");
        final Optional<String> name = str.filter(n -> n.startsWith("M"));
        System.out.println(name.isPresent());

        final Optional<String> nameUpperCase= name.map(String::toUpperCase);

        System.out.println(nameUpperCase.isPresent());



    }
}

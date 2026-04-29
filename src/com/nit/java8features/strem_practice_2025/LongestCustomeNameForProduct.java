package com.nit.java8features.strem_practice_2025;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

record Product(String name,String product)
{

}

public class LongestCustomeNameForProduct {
    public static void main(String[] args) {

        final List<Product> productList = Arrays.asList(
                new Product("ManojKumar", "IPHONE"),
                new Product("Nithin", "IPHONE"),
                new Product("Venkatesh", "ONEPLUS"),
                new Product("Suresh", "ONEPLUS"),
                new Product("SheshiKumar", "Vivo")
        );

        final Map<String, String> collect = productList.stream().collect(Collectors.groupingBy(Product::product,
                Collectors.collectingAndThen(Collectors.toList(), pro -> pro.stream().map(Product::name).max(Comparator.comparing(String::length)).get())
        ));
        System.out.println(collect);


    }
}

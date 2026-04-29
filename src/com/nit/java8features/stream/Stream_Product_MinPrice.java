package com.nit.java8features.stream;

import java.util.*;

record Product(Integer productId, String productName, Double productPrice) {

}

public class Stream_Product_MinPrice {

	public static void main(String[] args) {

		List<Product> products=new ArrayList<>();

		products.add(new Product(1,"Laptop",600.0));
		products.add(new Product(1,"Phone",5000.0));
		products.add(new Product(1,"Laptop",60000.0));

		Optional<Product> min = products.stream().min(Comparator.comparing(Product::productPrice));
		min.ifPresent(System.out::println);

	}
}

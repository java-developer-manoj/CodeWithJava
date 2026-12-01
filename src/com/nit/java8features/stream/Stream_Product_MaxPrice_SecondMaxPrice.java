package com.nit.java8features.stream;

import java.util.Comparator;
import java.util.Optional;
import java.util.stream.Stream;

record Product1(Integer productId, String productName, Integer productPrice) {

}

public class Stream_Product_MaxPrice_SecondMaxPrice {

	public static void main(String[] args) {

		Stream<Product1> stream = Stream.of(

				new Product1(1, "Laptop", 45000), new Product1(3, "Mobile", 70000), new Product1(2, "Watch", 48000),
				new Product1(4, "Fridge", 15000)

		);
		/*
		 * Optional<Product1> max =
		 * stream.max(Comparator.comparing(Product1::productPrice)); max.ifPresent(price
		 * -> System.out.println(price));
		 */
		/*
		 * List<Product1> collect =
		 * stream.sorted((name1,name2)->name1.productName().compareTo(name2.productName(
		 * ))).collect(Collectors.toList()); System.out.println(collect);
		 */


		final Product1 product1 = stream.sorted(Comparator.comparing(Product1::productPrice)).skip(1).findFirst().get();
		System.out.println(product1);

	}
}
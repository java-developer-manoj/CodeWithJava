package com.nit.java8features.stream;

import java.util.Comparator;
import java.util.Optional;
import java.util.stream.Stream;

public class String_Find_HighestLength_String {

	public static void main(String[] args) {

		Stream<String> names = Stream.of("Manoj", "Nithin", "Venkatesh");
		Optional<String> max1 = names.max(Comparator.comparing(String::length));
		System.out.println(max1.get());

	}
}

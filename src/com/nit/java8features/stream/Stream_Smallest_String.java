package com.nit.java8features.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Stream_Smallest_String {

	public static void main(String[] args) {

		List<String> strings = Arrays.asList("aaaaa","abc","apple", "banana", "orange", "grape");

		Optional<String> first = strings.stream().min(Comparator.comparing(String::length));
		System.out.println(first.get());
	}

}

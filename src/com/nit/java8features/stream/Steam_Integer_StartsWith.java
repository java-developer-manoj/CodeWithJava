package com.nit.java8features.stream;

import java.util.List;
import java.util.stream.Collectors;

public class Steam_Integer_StartsWith {

	public static void main(String[] args) {

		List<Integer> numbers = List.of(11, 44, 22, 3, 5, 19,21, 99, 88, 76, 8);

		final List<Integer> integers = numbers.stream().filter(num -> String.valueOf(num).startsWith("1")).toList();
		System.out.println(integers);

	}

}

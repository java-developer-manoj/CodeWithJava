package com.nit.java8features.stream;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Stream_Peek_Map {

	public static void main(String[] args) {

		Stream<String> numbers = Stream.of("Apple", "Mango", "Grapes", "Kiwi", "pomogranate");

		List<Integer> collect = numbers.peek(str -> System.out.println(str.toUpperCase()))
				.map(String::length).collect(Collectors.toList());

		System.out.println(collect);
	}

}

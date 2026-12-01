package com.nit.java8features.stream;

import java.util.Optional;
import java.util.stream.Stream;

public class Stream_FindFirst {

	public static void main(String[] args) {

		Stream<Integer> i = Stream.of(11, 22, 33, 55, 4, 4, 56, 6, 90);
		final Optional<Integer> first = i.findFirst();
		System.out.println(first.get());
	}

}

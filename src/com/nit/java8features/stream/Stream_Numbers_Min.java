package com.nit.java8features.stream;

import java.util.OptionalInt;
import java.util.stream.Stream;

public class Stream_Numbers_Min {

	public static void main(String[] args) {
		Stream<Integer> stream = Stream.of(12, 13, 54, 78, 95, 665, 5, 54, 75);

		OptionalInt min = stream.mapToInt(num -> num).min();
		System.out.println(min.getAsInt());

	}

}

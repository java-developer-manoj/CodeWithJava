package com.nit.java8features.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;

public class Stream_String_SecondHighestLengthString {

	public static void main(String[] args) {

		String str = "Iam Learning Stream API In Java";
		Optional<String> first = Arrays.stream(str.split(" ")).sorted(Comparator.comparing(String::length).reversed()).skip(1)
				.findFirst();
		System.out.println(first.get());

	}

}

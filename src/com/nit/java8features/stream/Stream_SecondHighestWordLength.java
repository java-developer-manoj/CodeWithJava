package com.nit.java8features.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;

public class Stream_SecondHighestWordLength {

	public static void main(String[] args) {
		String str = "Iam Learning Stream API In Java";

		String[] s = str.split(" ");


		final Optional<String> max = Arrays.stream(s).max(Comparator.comparing(String::length));
		System.out.println(max.get());

	}

}

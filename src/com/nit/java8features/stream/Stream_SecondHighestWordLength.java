package com.nit.java8features.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;

public class Stream_SecondHighestWordLength {

	public static void main(String[] args) {
		String str = "Iam Learning Stream API In Java";

		final String s = Arrays.stream(str.split(" ")).max(Comparator.comparing(String::length)).get();
		System.out.println(s);
	}

}

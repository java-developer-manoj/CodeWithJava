package com.nit.java8features.stream;

import java.util.Arrays;

public class Stream_StringRemoveDuplicate {

	public static void main(String[] args) {

		String str = "abscabscanbvc";

		String[] split = str.split("");

		Arrays.stream(split).distinct().forEach(System.out::print);

	}

}

package com.nit.java8features.stream;

import java.util.Arrays;
import java.util.stream.Stream;

public class Stream_StringArray_Add {

	public static void main(String[] args) {

		String[] arr = new String[] { "11", "22" };
		Stream<String> stream = Arrays.stream(arr);
		int sum = stream.mapToInt(Integer::valueOf).sum();
		 System.out.println(sum);
		
			/*
			 * OptionalDouble average = stream.mapToInt(Integer::parseInt).average();
			 * System.out.println(average);
			 */
	}

}

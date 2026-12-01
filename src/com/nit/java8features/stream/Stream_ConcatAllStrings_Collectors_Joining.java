package com.nit.java8features.stream;

import java.util.List;
import java.util.stream.Collectors;

/*
 * separate strings converted into single string
 */
public class Stream_ConcatAllStrings_Collectors_Joining {

	public static void main(String[] args) {


		List<Integer> str=List.of(1,22,3,4);
		final String collect = str.stream().map(String::valueOf).collect(Collectors.joining());
		System.out.println(collect);
	}

}

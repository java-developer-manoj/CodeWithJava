package com.nit.java8features.stream;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Stream_Remove_All_NonNumeric_FromString {

	public static void main(String[] args) {


		List<String>list=List.of("abc9e","ah34j","lkj89k");

		final Pattern compile = Pattern.compile("[0-9]");

		final List<String> list1 = list.stream().map(s -> compile.matcher(s).replaceAll("")).toList();
		System.out.println(list1);
	}


}

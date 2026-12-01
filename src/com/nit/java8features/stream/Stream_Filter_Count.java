package com.nit.java8features.stream;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Stream_Filter_Count {

	public static void main(String[] args) {
		Stream<String> stream = Stream.of("Manoj", "Nithin", "Venkatesh", "Sai", "Raju","Manoj");


		final String key = stream.collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).
				entrySet().stream().max(Map.Entry.comparingByValue()).get().getKey();
		System.out.println(key);

	}

}

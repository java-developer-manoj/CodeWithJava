package com.nit.java8features.stream;

import java.util.Arrays;
import java.util.List;

public class Stream_filter_Sorted_Distinct_ForEach {

	public static void main(String[] args) {

		List<String> li = Arrays.asList("Raju", "Ravi", "Anil","Roshan", "Ramesh", "Manoj", "Nithin", "Raju");

		li.stream().filter(r->r.startsWith("R")).forEach(System.out::println);
	}

}

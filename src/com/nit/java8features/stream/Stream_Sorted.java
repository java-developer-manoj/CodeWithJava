package com.nit.java8features.stream;

import java.util.Comparator;
import java.util.List;

public class Stream_Sorted {

	public static void main(String[] args) {

		List<String> list = List.of("Manoj", "Anil", "Nithin", "Venky", "Sai", "Manoj");
		List<String> ascending = list.stream().distinct().sorted().toList();
		System.out.println("Names Ascending Order :" + ascending);
		List<String> descending = list.stream().distinct().sorted(Comparator.reverseOrder())
				.toList();
		System.out.println("Names Descending Order :" + descending);

	}

}

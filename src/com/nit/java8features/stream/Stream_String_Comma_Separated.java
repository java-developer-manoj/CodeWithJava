package com.nit.java8features.stream;

import java.util.List;
import java.util.stream.Collectors;

public class Stream_String_Comma_Separated {

	public static void main(String[] args) {
		List<String> list = List.of("Manoj", "Nithin", "Vamshi", "aio");
		String collect = list.stream().collect(Collectors.joining(","));
		System.out.println(collect);
	}

}

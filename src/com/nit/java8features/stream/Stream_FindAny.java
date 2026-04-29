package com.nit.java8features.stream;

import java.util.Optional;
import java.util.stream.Stream;

public class Stream_FindAny {

	public static void main(String[] args) {

		Stream<String> stream = Stream.of("Rajesh", "Rakesh", "Manoj", "Nithin", "Vamshi");
		Optional<String> any = stream.filter(names -> names.startsWith("R")).findAny();
		any.ifPresent(System.out::println);
	}

}

package com.nit.java8features.stream;

import java.util.List;
import java.util.stream.Stream;

public class String_RemoveAllSpacesFromString {

	public static void main(String[] args) {
		Stream<String> stream = Stream.of("R avi", "Raj u", "Ma noj", "Nit hin", "Ma noj");
		final List<String> list = stream.map(s -> s.replaceAll(" ", "")).toList();
		System.out.println(list);
	}

}

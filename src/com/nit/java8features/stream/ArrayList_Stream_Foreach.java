package com.nit.java8features.stream;

import java.util.ArrayList;
import java.util.stream.Stream;

public class ArrayList_Stream_Foreach {

	public static void main(String[] args) {

		ArrayList<String> al = new ArrayList<String>();
		al.add("C");
		al.add("C++");
		al.add("Java");
		al.add("Spring");
		al.add("SpringBoot");
		al.add("Html");
		al.add("Css");
		Stream<String> stream = al.stream();
		stream.forEach(System.out::println);

	}

}

package com.nit.java8features.stream;

import java.util.stream.Stream;

public class Stream_Contains_Count {

	public static void main(String[] args) {


		Stream<String> ddd = Stream.of("ddd", "gg", "gjd", "kk");
		long h = ddd.filter(a -> a.contains("g")).count();
		System.out.println(h);

	}

}

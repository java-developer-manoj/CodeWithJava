package com.nit.java8features.stream;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Stream_IntegerList_Frequency {

	public static void main(String[] args) {

//		Stream<Integer> stream = Stream.of(1, 2, 4, 8, 3, 4, 5, 6, 7, 8, 9);
//		Map<Integer, Long> collect = stream.collect(Collectors.groupingBy(i -> i, Collectors.counting()));
//		System.out.println(collect);


		Map<String,Integer> map=new HashMap<>();
		map.put("Manoj",200);
		map.put("Arun",100);
		map.put("Jay",300);
		map.put("Nirbhai",400);
		final List<Map.Entry<String, Integer>> list = map.entrySet().stream().sorted(Map.Entry.comparingByValue()).toList();
		System.out.println(list);

		final List<Map.Entry<String, Integer>> list1 = map.entrySet().stream().sorted(Map.Entry.<String, Integer>comparingByValue().reversed()).toList();
		System.out.println(list1);


	}

}

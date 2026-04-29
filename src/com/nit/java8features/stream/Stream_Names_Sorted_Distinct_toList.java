package com.nit.java8features.stream;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Stream_Names_Sorted_Distinct_toList {

	public static void main(String[] args) {

//		List<String> li1 = List.of("Manoj", "Raju", "Venkatesh", "Anil", "Nithin");
//		List<String> li2 = List.of("Manoj", "Nirbhai", "Venkatesh", "Kittu", "Nithin");
//
//		List<String> collect = li1.stream().filter(list -> li2.contains(list)).collect(Collectors.toList());
//		System.out.println(collect);


//		Map<String,Integer> map=new HashMap<>();
//		map.put("Manoj",100);
//		map.put("Kittu",300);
//		map.put("Nirbhai",400);
//		map.put("Anil",200);
//
//		List<Map.Entry<String, Integer>> collect = map.entrySet().stream().sorted((n1,n2)->n1.getValue()-n2.getValue()).collect(Collectors.toList());
//		System.out.println(collect);


		String str="Iam Java good Java good Iam Aem";

		Map<String, Long> collect = Arrays.stream(str.split(" ")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		System.out.println(collect);

	}

}

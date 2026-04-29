package com.nit.java8features.stream;

import java.util.List;

public class Stream_List_Count {

	public static void main(String[] args) {
		List<Integer> li = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
          long count = li.stream().count();
          System.out.println(count);
		
	}

}

package com.nit.map;

import java.util.HashMap;
import java.util.Map;

public class HashMap_Unordered {

	public static void main(String[] args) {

		Map<String, Integer> map = new HashMap<String, Integer>();
		map.put("Virat", 123);
		map.put("Dhoni", 183);
		map.put("Ashwin", 122);
		map.put("Hardik", 176);
		map.put("Bumrah", 110);
		map.put("Nithish", 109);
		System.out.println(map);

		Integer id = map.get("Virat");
		System.out.println(id);// 123

		Integer id1 = map.get("Kohli");
		System.out.println(id1);// null because kohli is not available
		map.forEach((k, v) -> System.out.println("Key :" + k + "Value :" + v));
		
	}

}

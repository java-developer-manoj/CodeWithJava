package com.nit.map;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class HashMap_PutAll {

	public static void main(String[] args) {
		HashMap<Integer, String> map = new HashMap<Integer, String>();
		map.put(1, "C");
		map.put(4, "C++");
		map.put(3, "Java");
		map.put(2, "Python");
		map.put(5, ".Net");
		System.out.println("Map " + map);
        HashMap<Integer, String> newMap = new HashMap<Integer, String>(map);
		newMap.put(4, "JavaScript");
		System.out.println("NewMap " + newMap);
 
		
	}

}

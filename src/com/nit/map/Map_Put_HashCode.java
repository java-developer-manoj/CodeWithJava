package com.nit.map;

import java.util.HashMap;
import java.util.Map;

public class Map_Put_HashCode {

	public static void main(String[] args) {

		Map<String, String> map = new HashMap<>();
		map.put("Anji", "Dilskunagar");
		map.put("Nithin", "Vizag");
		map.put("Manoj", "Madhuranagar");
		String put = map.put("Manoj", "Ameerpet");
		System.out.println(put);//madhuranagar
		System.out.println(map);
		System.out.println(map.size());

		String str1 = "Manoj";
		Object str2 = new String("Manoj");
		System.out.println(str1.hashCode());
		System.out.println(str2.hashCode());

		Map<Integer, String> map2 = new HashMap<>();

		map2.put(123, "Manoj");
		map2.put(new Integer(123), "hi");
		System.out.println(map2.size()+"  "+map2);
		String str = "A";
		System.out.println(str.hashCode());// 65

	}

}

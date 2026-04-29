package com.nit.map;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiFunction;

public class HashMap_Product_Compute {

	public static void main(String[] args) {

		Map<String, Double> map = new LinkedHashMap<String, Double>();
		addProduct(map, "Laptop", 70000.0);
		addProduct(map, "Watch", 4000.0);
		addProduct(map, "Phone", 30000.0);
		addProduct(map, "Fridge", 20000.0);

		ShowMap("Before Compute", map);
		String updateProductName = "Rolex";

		ComputUpdate(map, updateProductName, (key, value) -> value * 9);
		ShowMap("After Compute", map);

	}

	private static void ShowMap(String string, Map<String, Double> map) {
		System.out.println(string);
		map.forEach((k, v) -> System.out.println(k + " : " + v));
	}

	private static void ComputUpdate(Map<String, Double> map, String updateProductName,
			BiFunction<String, Double, Double> function) {
		map.compute(updateProductName, (product, currentPrice) -> function.apply(updateProductName, currentPrice));
	}

	private static void addProduct(Map<String, Double> map, String key, Double value) {
		map.put(key, value);
	}

}

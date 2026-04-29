package com.nit.enumexample;

public class EnumWithOrdinalMethod {

	enum Season {
		SUMMER, RAINY, WINTER, SPRING;

	}

	public static void main(String[] args) {

		Season[] seasons = Season.values();

		for (Season season : seasons) {
			System.out.println(season + " :" + season.ordinal());
		}
	}

}

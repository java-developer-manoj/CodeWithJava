package com.nit.enumexample;

public class EnumWithValuesMethod {

	enum Season {
		SUMMER, RAINY, WINTER, SPRING;

	}

	public static void main(String[] args) {

		Season[] seasons = Season.values();

		for (Season season : seasons) {
			System.out.println(season);
		}

	}

}

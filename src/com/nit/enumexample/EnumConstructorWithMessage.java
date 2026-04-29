package com.nit.enumexample;

enum Season {

	 SUMMER("UnPleasent"), RAINY("Rain"), WINTER;

	String msg;

	 Season(String msg) {
		this.msg = msg;
	}

	 Season() {

	}

	public String getMessage() {
		return msg;
	}
}

public class EnumConstructorWithMessage {

	public static void main(String[] args) {

		Season[] values = Season.values();

		for (Season value : values) {
			System.out.println(value + " :" + value.getMessage());
		}

	}

}

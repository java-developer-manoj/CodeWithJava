package com.nit.string;

public class Immutable {

	static Integer i = 29;
	public static void main(String[] args) {
		modify(i);
		System.out.println(i);
	}


	private static void modify(Integer i) {
		i = 200;
		System.out.println(i);
	}
}

package com.nit.statica.nonstatic;

public class StaticVariables {

	static int x = 10;

	public static void main(String[] args) {

		StaticVariables sn = new StaticVariables();
		StaticVariables sn1 = new StaticVariables();
		++sn.x;
		--sn1.x;
		System.out.println(sn.x);
		System.out.println(sn1.x);

	}

}

package com.nit.statica.nonstatic;

public class NonStaticVariables {

	 int x = 10;

	public static void main(String[] args) {

		NonStaticVariables sn = new NonStaticVariables();
		NonStaticVariables sn1 = new NonStaticVariables();
		++sn.x;
		--sn1.x;
		System.out.println(sn.x);
		System.out.println(sn1.x);

	}

}

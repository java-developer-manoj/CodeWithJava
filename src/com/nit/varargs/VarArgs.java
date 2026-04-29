package com.nit.varargs;

class User {

	public void m1(int... x) {
		for (int i=0;i<x.length;i++) {
			System.out.println(x[i]);
		}
	}

}

public class VarArgs {

	public static void main(String[] args) {

		User u = new User();
		u.m1(10);
		
		u.m1(20,30);
		u.m1(20,30,40);

	}

}

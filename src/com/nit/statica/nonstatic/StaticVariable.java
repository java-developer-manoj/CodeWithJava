package com.nit.statica.nonstatic;

public class StaticVariable {

	static Integer num=50;

	public static void main(String[] args) {

		System.out.println(System.identityHashCode(num));
		modify();
		System.out.println(num);
		System.out.println(System.identityHashCode(num));
	}
	private static void modify() {
		for (int i=0;i<5;i++){
			num++;
		}
	}

}

package com.nit.abstraction;

interface G {

	 default void m1() {
		System.out.println("Default method of G class!!");
	}
}

interface H {
	 default void m1() {
		System.out.println("Default method of H class!!");
	}
}

class I implements G, H {

	@Override
	public void m1() {
		System.out.println("m1 method of I class!!");
		G.super.m1();
		H.super.m1();
	}

}

public class MultipleInheritanceWithInterface {

	public static void main(String[] args) {
		G g = new I();
		g.m1();
		System.out.println("--------------------------");
		H h = new I();
		h.m1();
		System.out.println("--------------------------");
		I i = new I();
		i.m1();
	}

}

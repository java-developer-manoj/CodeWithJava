package com.nit.sealedclasses;

sealed class Bird permits Hi, Parrot, Peacock {

	static int x=100;
	 int y=200;

	public void fly() {
		System.out.println("Bird flying");
	}

	{
		System.out.println("non-static-block");
	}

	static {
		System.out.println("static-block");
	}

}



final class Hi extends  Bird{

}



sealed class Peacock extends Bird {

	@Override
	public void fly() {
		System.out.println("Peacock flying");

	}
}

 non-sealed class Parrot extends Bird {

	@Override
	public void fly() {
		System.out.println("Parrot flying");

	}
}

final class Pichuka extends Peacock {

	@Override
	public void fly() {
		System.out.println("Pichuka flying");

	}

}

public class Sealed1 {

	public static void main(String[] args) {

		Bird b = new Bird();
		b.fly();
		Peacock p = new Peacock();
		p.fly();

		Parrot pa = new Parrot();
		pa.fly();

		Pichuka pi = new Pichuka();
		pi.fly();

		System.out.println("===========================");
		Bird bi = null;

		bi = new Peacock();
		bi.fly();
		bi = new Parrot();
		bi.fly();
		bi = new Pichuka();
		bi.fly();
	}

}

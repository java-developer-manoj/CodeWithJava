package com.nit.polymorphism;

class Laptop{
	
	public void m1(Laptop l)
	{
		System.out.println("Laptop");
	}

}
class Mobile extends Laptop{
	public void m1(Mobile m)
	{
		System.out.println("Mobile");
	}
}


public class Test1 {

	public static void main(String[] args) {

		Laptop l=new Mobile();
		l.m1(l);
	}

}

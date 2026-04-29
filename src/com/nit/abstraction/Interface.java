package com.nit.abstraction;

/*if we write any variable inside interface by default it is  public static final
 * 
 * we can't write static and non static blocks
 * 
 * we can't write concrete methods inside interface
 * we can't write constructor
 * 
 * from java 1.8 default method and 1.9 we can write only public static void method(){},private static void method(){}
 *  and private void method(){}
 * 
 */
interface Moveable {
	 int speed = 100;// public static final


    void move();// public abstract

}

class Bike implements Moveable {

int speed=200;
	@Override
	public void move() {

		System.out.println("Bike speed is :" + speed);
	}

}

public class Interface {

	public static void main(String[] args) {

		Moveable m = new Bike();
		m.move();
		System.out.println(m.speed);

		C1 c=new C1();
		c.m1();
	}

}


abstract class A1 {

	void m1()
	{
		System.out.println("abstract");
	}
}

interface B1{
	void m1();
}

class C1 extends A1 implements B1 {

	@Override
	public void m1() {
		System.out.println("c1");
		super.m1();
	}
}




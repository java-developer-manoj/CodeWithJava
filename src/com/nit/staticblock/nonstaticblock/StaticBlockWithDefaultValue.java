package com.nit.staticblock.nonstaticblock;

/*
 * It is clear that static variables are initialize with default values
 */
class Demo {
	static int x;
	static {
		System.out.println(x);
	}
	int y=200;

}

public class StaticBlockWithDefaultValue {

	public static void main(String[] args) {
		Demo demo = new Demo();
		System.out.println(Demo.x);
		System.out.println(demo.y);
	}

}

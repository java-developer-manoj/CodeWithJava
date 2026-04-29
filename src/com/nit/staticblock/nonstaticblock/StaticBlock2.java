package com.nit.staticblock.nonstaticblock;

class Test {

	static int x;

	static {
		x = 100;
		System.out.println(x);
	}

	static {
		x = 200;
		System.out.println(x);
	}
	static {
		x = 300;
		System.out.println(x);
	}

	{
		System.out.println(x);
	}


}

public class StaticBlock2 {

	public static void main(String[] args) {

		System.out.println("main method " + Test.x);
	}

}

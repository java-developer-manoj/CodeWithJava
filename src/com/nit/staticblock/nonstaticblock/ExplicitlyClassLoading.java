package com.nit.staticblock.nonstaticblock;

class Sample {
	static {
		System.out.println("Sample class static block");
	}
}

public class ExplicitlyClassLoading {
	public static void main(String[] args) throws Exception {
		System.out.println("Main");
		Class.forName("com.nit.staticblock.nonstaticblock.Sample");
	}

}

package com.nit.statica.nonstatic;

public class NonStaticBlock2 {
	int x;
	{
		x = 100;
		System.out.println(x);
		int x = 100;
		System.out.println(x);
	}
	{

		x = 300;
		System.out.println(x);
	}

	public NonStaticBlock2() {
		x = 500;
		System.out.println(x);
		{
			System.out.println(x + 100);
		}
	}

	public static void main(String[] args) {
		new NonStaticBlock2();

		{
			System.out.println("Hello");
		}
	}

}

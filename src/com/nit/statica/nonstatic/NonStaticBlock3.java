package com.nit.statica.nonstatic;

public class NonStaticBlock3 {

	int x = 10;
	
	{
		x = 20;
		System.out.println(x);
	}

	public NonStaticBlock3() {
		x = 30;
		System.out.println(x);
		{
			x = 50;
			System.out.println(this.x);
		}
	}

	public static void main(String[] args) {
		 int xx = new NonStaticBlock3().x;
		System.out.println(xx);
	}

}

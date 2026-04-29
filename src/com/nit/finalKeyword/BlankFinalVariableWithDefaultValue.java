package com.nit.finalKeyword;

class Home {

	final int a;

	{
		m1();
		a = 100;
	}

	public void m1() {

		System.out.println(a);
	}

}

public class BlankFinalVariableWithDefaultValue {

	
	public static void main(String[] args) {
		Home h=new Home();
		System.out.println(h.a);
	}
}

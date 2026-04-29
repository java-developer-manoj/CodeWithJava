package com.nit.inheritance;



public class Sub extends Super {

	public void show() {
		System.out.println(this.x);
		System.out.println(this.y);

		System.out.println(getX());
		System.out.println(getY());
	}

	public static void main(String[] args) {
		Sub s = new Sub();
		s.initialize();
		s.show();
		
	}
}

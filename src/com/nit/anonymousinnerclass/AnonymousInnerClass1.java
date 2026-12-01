package com.nit.anonymousinnerclass;


class Outer {
	public static  int x = 10;

	  class Inner {
		  void show() {
			  Outer o=new Outer();
			  o.x=80;
			System.out.println(o.x);

		}
	}

}



public class AnonymousInnerClass1 {

	public static void main( String[] args) {
		 Outer.Inner inner = new Outer().new Inner();
		inner.show();
		Outer oo=new Outer();
		System.out.println(oo.x);
	}

}

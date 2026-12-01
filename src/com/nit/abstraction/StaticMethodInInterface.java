package com.nit.abstraction;

interface Drawable {

	 static void drawing()// by default public abstract//
	 {
		System.out.println("Static method of drawable interface!!");
	}


}

class Uff implements Drawable {
	/* @Override */// static methods never override in subclass
	static void drawing()// by default public
	{
		System.out.println("Static method of Uff class!!");
	}

}

public class StaticMethodInInterface {

	public static void main(String[] args) {

		Drawable.drawing();// if we want call interface static method we can directly call with interface//
							// name

		Uff d = new Uff();
		d.drawing();

		Uff.drawing();
	}

}

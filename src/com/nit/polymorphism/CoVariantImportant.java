package com.nit.polymorphism;

class Thar{

	public Thar ride()
	{
		return this;
	}
}

class BMW extends Thar{
	
	@Override
	public BMW ride()
	{
		return this;
	}
	
	
}


public class CoVariantImportant {

	public static void main(String[] args) {

		
		Thar t=new BMW();
		/*
		 * BMW b= t.ride(); Co-variant always returns super class object  not child
		 */
		Thar ride = t.ride();
	}

}

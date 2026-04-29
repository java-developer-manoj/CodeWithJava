package com.nit.polymorphism;

class Human {

	public String name = "Human";

	public void call() {
		System.out.println("Call Human");
	}

}

class Men extends Human {
	public String name = "men";

	@Override
	public void call() {
		System.out.println("Call men");
	}

}

public class VariableShadowWithInheritance {

	public static void main(String[] args) {

		Human h=new Human();
	  System.out.println(h.name);//Human
		h.call();//Call Human
		
		Men m=new Men();
		  System.out.println(m.name);//men
			m.call();//Call men
			
			Human m1=new Men();
			m1.call();//call men
			System.out.println(m1.name);//Human
			
			/*
			 * Variables can't override but methods can be over ride
			 * 
			 * based on the reference variable that variable will be called
			 * 
			 * If In case that variable not available in that class that shows error
			 */
			
	}

}

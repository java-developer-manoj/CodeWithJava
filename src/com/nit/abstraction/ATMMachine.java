package com.nit.abstraction;

public abstract class ATMMachine {

	public abstract void deposit();
	public abstract void withdraw();

	public  void checkBalance() {
		System.out.println("Check Balance!!!");

	}

}

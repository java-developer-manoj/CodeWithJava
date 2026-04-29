package com.nit.inheritance;

class Uff {
	protected int balance = 25000;

}

class Foo extends Uff {
	protected int balance = 45000;
	public void getBalance(){
		System.out.println(balance);
		System.out.println(super.balance);

	}
	public void addBalance() {

		System.out.println("Balance " + (this.balance + super.balance));
	}
}

public class VariableShadowInInheritance {

	public static void main(String[] args) {
		Foo f = new Foo();
		System.out.println(f.balance);
		f.getBalance();
		f.addBalance();
	}

}

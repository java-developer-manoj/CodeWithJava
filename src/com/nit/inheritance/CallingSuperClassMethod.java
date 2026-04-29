package com.nit.inheritance;

class Andrioid {

	public void call() {
		System.out.println("Andrioid");
	}

}

class IPhone extends Andrioid {

	public void call() {
		System.out.println("IPhone");
		super.call();
	}

}

public class CallingSuperClassMethod {

	public static void main(String[] args) {

		IPhone i = new IPhone();
		i.call();
	}

}

package com.nit.polymorphism;

class RBI {

	private void loan() {
		System.out.println("RBI Loan");
	}

}

class SBI extends RBI {

	/* @Override If we over ride private method it shows compilation error */
	public void loan() {
		System.out.println("SBI Loan");
	}
}

public class MethodOverRidingWithPrivateMethod {

	public static void main(String[] args) {

		RBI r = new RBI();
		/* r.loan(); Private method we can't access outside of the class */
		RBI s1 = new SBI();
		/* s1.loan(); Private method we can't access outside of the class */
		SBI s = new SBI();
		s.loan();//SBI loan
	}

}

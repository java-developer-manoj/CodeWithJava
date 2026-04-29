package com.nit.sealedclasses;

sealed class OnlineClass permits Laptop, Mobile {

	public void attendOnline() {
		System.out.println("Online class!!");
	}

}

 non-sealed class Laptop extends OnlineClass {

	@Override
	public void attendOnline() {
		System.out.println("Attend Online class through laptop!!");
	}
}

final class Mobile extends OnlineClass {

	@Override
	public void attendOnline() {
		System.out.println("Attend Online class through mobile!!");
	}
}

public class Sealed2 {

	public static void main(String[] args) {

		OnlineClass oc = null;
		oc = new Laptop();
		oc.attendOnline();
		oc = new Mobile();
		oc.attendOnline();
	}

}

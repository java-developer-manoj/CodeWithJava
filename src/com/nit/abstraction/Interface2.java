package com.nit.abstraction;

interface HotDrink {
	void prepare();
}

class Tea implements HotDrink {

	@Override
	public void prepare() {
		System.out.println("Tea Preparing!!");
	}

}

class Coffe implements HotDrink {

	@Override
	public void prepare() {
		System.out.println("Coffe Preparing!!");
	}

}

class Horlicks implements HotDrink {

	@Override
	public void prepare() {
		System.out.println("Horlicks Preparing!!");

	}

}

class Restaurant {

	public static void prepareHotDrink(HotDrink hd) {
		hd.prepare();
	}

}

public class Interface2 {

	public static void main(String[] args) {

		Restaurant.prepareHotDrink(new Tea());
		Restaurant.prepareHotDrink(new Coffe());
		Restaurant.prepareHotDrink(new Horlicks());

	}

}

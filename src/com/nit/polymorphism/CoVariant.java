package com.nit.polymorphism;

import java.io.FileNotFoundException;
import java.io.IOException;

class Hero {

}

class Heroine extends Hero {

}

class Prabhas {

	public Hero type() {
		System.out.println("Hero");
		return new Hero();
	}

}

class Anushka extends Prabhas {

	@Override
	public Heroine type() {
		System.out.println("Heroine");
		return new Heroine();
	}

}

public class CoVariant {

	public static void main(String[] args) {

		Prabhas pb = new Prabhas();
		Hero type = pb.type();
		Prabhas pb1 = new Anushka();
		Hero type2 = pb1.type();

	}

}

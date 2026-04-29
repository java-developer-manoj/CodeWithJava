package com.nit.abstraction;

interface High {

}

class Low implements High {

}

public class OverrideAllTheMethodsObjectClassInsideInterface {

	public static void main(String[] args) {
		High h = new Low();
		h.getClass();
		h.toString();
		h.getClass();
		h.hashCode();
	}
}

package com.nit.map;

import java.util.Hashtable;

public class Hashtable_PutIfKeyIsAbsent {

	public static void main(String[] args) {

		Hashtable<Integer, String> ht = new Hashtable<Integer, String>();

		ht.put(1, "Anji");
		ht.put(2, "Nithin");
		ht.put(3, "Venkatesh");
		ht.put(4, "Manoj");
		ht.put(5, "Raju");
		System.out.println("Before adding extra entries :"+ ht);
		ht.putIfAbsent(6, "Anil");
		ht.putIfAbsent(7, "Banu");
		ht.putIfAbsent(9, "Sai");
		ht.putIfAbsent(4, "Ajay");
		System.out.println("After adding extra entries :"+ ht);

	}

}

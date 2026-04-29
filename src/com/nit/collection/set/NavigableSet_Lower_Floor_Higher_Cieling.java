package com.nit.collection.set;

import java.util.NavigableSet;
import java.util.TreeSet;

public class NavigableSet_Lower_Floor_Higher_Cieling {

	public static void main(String[] args) {

		NavigableSet<Integer> nv = new TreeSet<Integer>();
		nv.add(15);
		nv.add(12);
		nv.add(14);
		nv.add(13);
		nv.add(17);
		nv.add(19);
		nv.add(16);
		System.out.println(nv);
		System.out.println(nv.lower(15));//14 just below
		System.out.println(nv.floor(15));//15 equal or just below
		System.out.println(nv.higher(15));//16just above
		System.out.println(nv.ceiling(15));//15 equal or just above

	}

}

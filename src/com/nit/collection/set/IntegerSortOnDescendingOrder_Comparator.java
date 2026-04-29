package com.nit.collection.set;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class IntegerSortOnDescendingOrder_Comparator {

	public static void main(String[] args) {

		ArrayList<Integer> al = new ArrayList<Integer>();
		al.add(11);
		al.add(15);
		al.add(12);
		al.add(1);
		al.add(8);
		al.add(9);
		al.add(6);
		al.add(5);
		al.add(10);
		Collections.sort(al);
		System.out.println(al);
		Collections.reverse(al);
		System.out.println(al);
		
		Comparator<Integer> comp = (i1, i2) -> (Integer.compare(i2,i1));
		al.sort(comp);
		System.out.println(al);

	}

}

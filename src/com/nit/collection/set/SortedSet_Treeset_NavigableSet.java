package com.nit.collection.set;

import java.util.NavigableSet;
import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSet_Treeset_NavigableSet {

	public static void main(String[] args) {

		SortedSet<Integer> ts = new TreeSet<Integer>();
		ts.add(120);
		ts.add(134);
		ts.add(122);
		ts.add(119);
		ts.add(112);
		ts.add(128);
		System.out.println("Sorted Set :" + ts);

		NavigableSet<Integer> nv = new TreeSet<Integer>();
		nv.add(120);
		nv.add(134);
		nv.add(122);
		nv.add(119);
		nv.add(112);
		nv.add(128);
		System.out.println("Navigable Set :" + nv);

	}

}

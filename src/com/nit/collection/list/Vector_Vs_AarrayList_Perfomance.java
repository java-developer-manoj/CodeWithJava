package com.nit.collection.list;

import java.util.ArrayList;
import java.util.Vector;

public class Vector_Vs_AarrayList_Perfomance {

	public static void main(String[] args) {

		Vector<Integer> v = new Vector<Integer>();
		long start = System.currentTimeMillis();
		for (int i = 0; i < 100000; i++) {
			v.add(i);
		}
		long end = System.currentTimeMillis();
		System.out.println("Vector Time :" + (end - start));

		ArrayList<Integer> a = new ArrayList<Integer>();
		start = System.currentTimeMillis();
		for (int i = 0; i < 100000; i++) {
			a.add(i);
		}
		end = System.currentTimeMillis();
		System.out.println("ArrayList Time :" + (end - start));

	}

}

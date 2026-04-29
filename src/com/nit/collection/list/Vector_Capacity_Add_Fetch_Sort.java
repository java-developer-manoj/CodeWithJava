package com.nit.collection.list;

import java.util.Collection;
import java.util.Collections;
import java.util.Vector;

import javax.swing.plaf.synth.SynthOptionPaneUI;

public class Vector_Capacity_Add_Fetch_Sort {

	public static void main(String[] args) {

		Vector<String> v = new Vector<>();
		v.add("Spring");
		v.add("Java");
		v.add("Python");
		v.add("Javascript");
		v.add("Html");
		v.add("Css");
		v.add("Css");
		System.out.println("Vector Capacity :" + v.capacity());

		for (int i = 0; i < v.size(); i++) {
			System.out.println(v.get(i));
		}

		Collections.sort(v);
		System.out.println("Sorting :" + v);

		System.out.println(v.firstElement());// firstElement
		System.out.println(v.lastElement());// last element


		System.out.println();
		String max = Collections.max(v);// highest length string
		String min = Collections.min(v);// lowest length string
		System.out.println(max + " " + min);




//		Vector<Integer> v = new Vector<>();
//		v.add(10);
//		v.add(20);
//		v.add(40);
//		v.add(20);
//		v.add(30);
//		v.add(5);
//		v.add(9);
//
//		System.out.println(v.capacity());
//
//
//
//
//		final Integer max = Collections.max(v);
//		final Integer min = Collections.min(v);
//		System.out.println(max);
//		System.out.println(min);
//
//		final Integer s = v.firstElement();
//		System.out.println(s);
//		final Integer s1 = v.lastElement();
//		System.out.println(s1);

	}

}

package com.nit.collection.set;

import java.util.NavigableSet;
import java.util.TreeSet;

public class NavigableSet_pollFirst_pollLast {

	public static void main(String[] args) {

		NavigableSet<Integer> nv = new TreeSet<Integer>();
		nv.add(10);
		nv.add(20);
		nv.add(30);
		nv.add(40);
		nv.add(50);
		
		System.out.println("Cieling 35 :" + nv.ceiling(35));
		System.out.println("Lower 40 :" + nv.lower(40));
		System.out.println("Higher 50 :" + nv.higher(50));
		System.out.println("Floor 20 : " + nv.floor(20));

		System.out.println("Poll Fist :" + nv.pollFirst());// 10
		System.out.println("poll Last :" + nv.pollLast());// 50

		System.out.println("After Poll Fist and Poll Last :" + nv);
	}

}

package com.nit.multithreading;

public class Thread_vs_Runnable {

	public static void main(String[] args) {

		/*
		 * In between extends Thread and Implements Runnable,Implements Runnable is
		 * Better
		 * 
		 * 1.In extending Thread class approach further we can't extend any other
		 * class,but implements runnable approach we can extend one class
		 * 
		 * 2.By extending Thread class our target is run method of sub class,but
		 * implementing runnable we can assign different targets as per our requirement
		 * so it is loose coupling.
		 * 
		 * 3.By extending Thread we can't implement lambda expression but by implement
		 * Runnable we can achieve lambda
		 */

	}

}

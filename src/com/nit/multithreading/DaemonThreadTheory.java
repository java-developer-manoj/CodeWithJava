package com.nit.multithreading;

public class DaemonThreadTheory {

	public static void main(String[] args) {

		/*
		 * DaemonThread 
		 * --------*-------- 
		 * It is a low priority thread which will run in
		 * the background to manage the memory.
		 * 
		 * It is a background thread.
		 * 
		 * JVM can't terminate this thread if any of the user thread is active.
		 * 
		 * Once all the user threads will be completed JVM automatically terminate the
		 * daemon thread.
		 * 
		 * In order to maker the thread as daemon thread we should use the
		 * setDaemon(true) method
		 * 
		 * The best example for daemon thread is garbage collector.
		 * 
		 * 
		 */

	}

}

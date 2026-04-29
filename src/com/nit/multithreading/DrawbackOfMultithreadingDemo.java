package com.nit.multithreading;

public class DrawbackOfMultithreadingDemo {

	public static void main(String[] args) {
		/*
		 * MultiThreading is good to complete our task as soon as possible. but in some
		 * situation it provides some wrong data or wrong result.
		 * 
		 * In data race condition,all the threads try to access the resource at the same
		 * time so the data will corrupt.
		 * 
		 * In MultiThreading if want to perform read operation and data is not updatable
		 * then MultiThreading is good.but if we want perform update operation then
		 * MultiThreading may produce wrong data or wrong result.
		 * 
		 */
	}

}

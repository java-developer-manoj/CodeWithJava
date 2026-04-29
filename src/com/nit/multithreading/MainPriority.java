package com.nit.multithreading;

public class MainPriority {

	public static void main(String[] args) {

		Thread thread = Thread.currentThread();
		System.out.println(thread.getPriority());
		Thread t1=new Thread();
		System.out.println(t1.getPriority());

	}

}

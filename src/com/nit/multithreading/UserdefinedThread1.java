package com.nit.multithreading;

/*
 * create user defined thread by implementing Runnable interface
 */
class ThreadImplement implements Runnable {

	@Override
	public void run() {

		System.out.println("ThreadDemo run method started!!");
		System.out.println(Thread.currentThread().getName());
		System.out.println("ThreadDemo run method ended!!");

	}

}

public class UserdefinedThread1 {

	public static void main(String[] args) {

		System.out.println("Main method started!!");
		Thread t = Thread.currentThread();
		System.out.println(t.getName());
		Runnable r = new ThreadImplement();
		Thread t1 = new Thread(r);
		t1.start();
		System.out.println("Main method ended!!");

	}

}

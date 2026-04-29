package com.nit.multithreading;
/*
 * Create user Defined Thread by extending Thread class
 */

class ThreadDemo extends Thread {

	@Override
	public void run() {
		System.out.println("ThreadDemo run method started!!");
		System.out.println(Thread.currentThread().getName());
		System.out.println("ThreadDemo run method ended!!");

	}
}

public class UserDefinedThread {

	public static void main(String[] args) throws InterruptedException {
		System.out.println("Main method started!!");
		Thread t = Thread.currentThread();
		System.out.println(t.getName());
		ThreadDemo td = new ThreadDemo();
		td.start();
		System.out.println("Main method ended!!");
		System.out.println(Thread.currentThread().getName());
	}

}

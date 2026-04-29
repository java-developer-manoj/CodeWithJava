package com.nit.multithreading;

class ThreadExample extends Thread {
	@Override
	public void run() {
		System.out.println("Child Thread is Running!!");
		System.out.println(Thread.currentThread().getName());
	}
}

public class ExceptionInMainThread {

	public static void main(String[] args) {
		System.out.println("Main method started!!");
		System.out.println(Thread.currentThread().getName());
		System.out.println("Before Exception :" + Thread.currentThread().isAlive());
		ThreadExample t1 = new ThreadExample();
		ThreadExample t2 = new ThreadExample();

		System.out.println("Before start method !!" + t1.isAlive() + t2.isAlive());
		t1.start();
		t2.start();
		System.out.println("After start method !!" + t1.isAlive() + t2.isAlive());
		int num = 10 / 0;
		System.out.println("After Exception :" + Thread.currentThread().isAlive());
		System.out.println("Main method ended!!");
	}

}

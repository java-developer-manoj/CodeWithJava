package com.nit.multithreading;

class MyThread extends Thread {

	@Override
	public void run() {
		System.out.println("ThreadDemo run method started!!");
		System.out.println(Thread.currentThread().getName());
		System.out.println("ThreadDemo run method ended!!");

	}
}

public class ThreadClassIsAliveMethod {

	public static void main(String[] args) {

		System.out.println("Main method started!!");
		Thread t = Thread.currentThread();
		System.out.println(t.getName());
		MyThread td = new MyThread();
		System.out.println("Before start method :" + td.isAlive());
		td.start();
		System.out.println("After start method :" + td.isAlive());
		System.out.println("Main method ended!!");
		System.out.println(Thread.currentThread().getName());

	}

}

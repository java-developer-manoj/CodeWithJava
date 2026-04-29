package com.nit.multithreading;

class Demo extends Thread {
	@Override
	public void run() {
		System.out.println("Child thread name is:" + Thread.currentThread().getName());
	}
}

public class ThreadClassGetNameMethod {

	public static void main(String[] args) {

		Demo d1 = new Demo();
		Demo d2 = new Demo();
		d1.start();
		d2.start();
		System.out.println("Main thread Name :" + Thread.currentThread().getName());
	}

}

package com.nit.multithreading;

class Sample extends Thread {

	@Override
	public void run() {
		String threadName = Thread.currentThread().getName();

		for (int i = 1; i <= 10; i++) {
			System.out.println(i + " :" + threadName);
		}
	}
}

public class ThreadLoops {

	public static void main(String[] args) {

		System.out.println("Main thread started!!");
		Sample s = new Sample();
		s.start();
		String threadName = Thread.currentThread().getName();
		for (int i = 1; i <= 10; i++) {
			System.out.println(i + " :" + threadName);
		}

		int i = 1;
		do {
			System.out.println(i);
			++i;
		} while (i <= 10);

	}

}

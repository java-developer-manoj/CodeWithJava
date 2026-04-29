package com.nit.multithreading;

class MyDaemon extends Thread {

	@Override
	public void run() {
		while (true) {
			System.out.println("Daemon thread is running...");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				System.out.println(e);
			}
		}
	}
}

public class DaemonThread {

	public static void main(String[] args) {

		MyDaemon t = new MyDaemon();

		// Set thread as daemon
		t.setDaemon(true);

		t.start();

		System.out.println("Main thread is running...");

		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			System.out.println(e);
		}

		System.out.println("Main thread finished");
	}
}

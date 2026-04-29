package com.nit.multithreading;

class Interrupt extends Thread {

	@Override
	public void run() {
		boolean interrupted = Thread.currentThread().isInterrupted();
		System.out.println(interrupted);

		for (int i = 0; i <= 10; i++) {
			System.out.println(i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				System.err.println("Thread is Interrupted!!");
			}
		}

	}

}

public class ThreadInturrpted1 {

	public static void main(String[] args) {
		Interrupt i = new Interrupt();
		i.start();
		i.interrupt();
		// Note:Main thread interrupt child thread

	}

}

package com.nit.multithreading;

class Interrupeted extends Thread {
	@Override
	public void run() {

		Thread.currentThread().interrupt();// child class itself interrupted
		boolean interrupted = Thread.currentThread().isInterrupted();
		System.out.println(interrupted);
		for (int i = 0; i <= 10; i++) {
			System.out.println(i);
			try {
				Thread.sleep(700);
			} catch (InterruptedException e) {
				System.err.println("Thread is interrupted!!");
			}
		}

	}
}

public class ThreadInterrupt2 {

	public static void main(String[] args) {

		Interrupeted it = new Interrupeted();
		it.start();
	}

}

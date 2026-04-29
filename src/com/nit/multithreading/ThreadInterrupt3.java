package com.nit.multithreading;

class MyRunnable implements Runnable {

	@Override
	public void run() {

		boolean interrupted = Thread.currentThread().isInterrupted();
		
			try {
				while (!interrupted) {
				System.out.println("Thread is running!!"+interrupted);
				Thread.sleep(500);
				}
			} catch (InterruptedException e) {
				System.out.println("Thread is interrupted!!");
			} finally {
				System.out.println("Resources will be released here!!");
			}
		}

	}



public class ThreadInterrupt3 {

	public static void main(String[] args) {

		Thread t = new Thread(new MyRunnable());
		t.start();

		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		t.interrupt();

	}

}

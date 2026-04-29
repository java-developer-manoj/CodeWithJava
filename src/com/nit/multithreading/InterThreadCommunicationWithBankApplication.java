package com.nit.multithreading;

class Customer {

	int balance = 50000;

	public synchronized void withdraw(int withdraw) {

		if (balance < withdraw) {
			System.out.println("Insufficient balance ..Wait for deposit!!");
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		balance = balance - withdraw;
		System.out.println("Withdraw Successfully done!! Your remaining balance is :" + balance);

	}

	public synchronized void deposit(int deposit) {

		System.out.println("Deposit is going on Please wait!!");
		balance = balance + deposit;
		System.out.println("deposit is successfully done!!");
		notify();
	}

}

public class InterThreadCommunicationWithBankApplication {

	public static void main(String[] args) {

		Customer c = new Customer();
		Thread son = new Thread(() -> c.withdraw(60000));
		Thread daddy = new Thread(() -> c.deposit(20000));
		son.start();
		daddy.start();

	}

}

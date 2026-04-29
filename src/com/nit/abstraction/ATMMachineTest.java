package com.nit.abstraction;

public class ATMMachineTest extends ATMMachine {

	@Override
	public void deposit() {
		System.out.println("Deposit the money!!");
	}

	@Override
	public void withdraw() {
		System.out.println("Withdraw the money!!!");

	}

	public static void main(String[] args) {
		ATMMachine am = new ATMMachineTest();
		am.deposit();
		am.withdraw();
		am.checkBalance();
	}

}

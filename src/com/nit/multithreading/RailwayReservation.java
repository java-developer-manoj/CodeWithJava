package com.nit.multithreading;

class Seat implements Runnable {

	int availableSeat = 1;
	int wantedSeat;

	public Seat(int seat) {
		this.wantedSeat = seat;
	}

	@Override
	public void run() {
		String name = Thread.currentThread().getName();

		if (availableSeat >= wantedSeat) {
			System.out.println(wantedSeat + " Seat is reserved for :" + name);
			availableSeat = availableSeat - wantedSeat;
		} else
			System.out.println("Berth is not available :" + name);
	}

}

public class RailwayReservation {

	public static void main(String[] args) {
		Seat s = new Seat(1);
		Thread t1 = new Thread(s, "Nithin");
		Thread t2 = new Thread(s, "Manoj");
		t1.start();
		t2.start();

	}

}

package com.nit.multithreading;

class Bank {
    int availableBalance = 30000;
    int withdrawBalance=20000;
}

public class BankApplication {

    public static void main(String[] args) {
        Bank bank = new Bank();

        final Runnable r = () -> {
            if(bank.availableBalance>= bank.withdrawBalance){
                System.out.println(bank.withdrawBalance+" taken by "+Thread.currentThread().getName());
            }
            else {
                System.out.println("Insufficient Balance");
            }

        };

        Thread t1=new Thread(r,"Arun");
        Thread t2=new Thread(r,"Manoj");
        t1.start();
        t2.start();

    }

}

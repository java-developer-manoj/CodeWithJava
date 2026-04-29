package com.nit.methodreturntype;

public class Main {

	public static void main(String[] args) {

		Customer_Customer cust=new Customer_Customer("Manoj", 501);
		 CardType card = CardsOnOffer.getOfferedCard(cust);
		 System.out.println(card);
	}

}

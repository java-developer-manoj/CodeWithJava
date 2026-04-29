package com.nit.methodreturntype;

public class CardType {

	private Customer_Customer customer;
	private String cardType;

	public CardType(Customer_Customer customer, String cardType) {
		super();
		this.customer = customer;
		this.cardType = cardType;
	}

	@Override
	public String toString() {
		return "The customer " +"'"+customer.getCustomerName()+"'"+ " is eligible for "+"'"+ cardType+"'"+"Card";
	}

}

package com.nit.methodreturntype;

public class CardsOnOffer {

	public static CardType getOfferedCard(Customer_Customer cust) {
		if (cust.getCreditPoints() > 100 && cust.getCreditPoints() <= 500) {
			CardType cp = new CardType(cust, "silver");
			return cp;
		} else if (cust.getCreditPoints() > 500 && cust.getCreditPoints() <= 1000) {
			CardType cp = new CardType(cust, "Gold");
			return cp;
		} else if (cust.getCreditPoints() > 1000) {
			CardType cp = new CardType(cust, "Platinum");
			return cp;
		} else {
			CardType cp = new CardType(cust, "EMI");
			return cp;
		}

	}

}

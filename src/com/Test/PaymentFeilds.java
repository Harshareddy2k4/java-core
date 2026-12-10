package com.Test;

abstract class Payment {
	double amount;
	double transactionfee;

	abstract void pay(double amount);

	void display() {
		System.out.println("AMOUNT :" + amount);
		System.out.println("TRANSACTION FEE :" + transactionfee);
		System.out.println("TOTAL AMOUNT :" + (amount + transactionfee));
	}
}

class Credit extends Payment {
	void pay(double amount) {
		System.out.println("**** CREDIT CARD CHARGES ****");
		this.amount = amount;
		transactionfee = 0.2 * amount;
		display();
	}
}

class Upi extends Payment {
	void pay(double amount) {
		System.out.println("**** UPI BANKING CHARGES **** ");
		this.amount = amount;
		transactionfee =0;
		display();
	}
}

class Netbanking extends Payment {
	void pay(double amount) {
		System.out.println("**** NET BANKING CHARGES ****");
		this.amount = amount;
		transactionfee = 10 ;
		display();
	}
}

public class PaymentFeilds {

	public static void main(String[] args) {
		Payment p;
		p = new Credit();
		p.pay(1000);
		p = new Upi();
		p.pay(1000);
		p = new Netbanking();
		p.pay(1000);
	}

}

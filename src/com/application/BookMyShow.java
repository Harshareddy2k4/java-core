package com.application;

class BookTickets {
	int total_tickets = 10;

	synchronized void booktickets(int tickets, String name) {
		System.out.println("TOTAL AVAILABLE SEATS :" + total_tickets);
		if (total_tickets >= tickets) {
			System.out.println("BOOKING SUCCESSFULL BY " + name + " & ENJOY THE MOVIE !!!");
			total_tickets = total_tickets - tickets;
			System.out.println("AVAILABLE TICKETS :" + total_tickets);
		} else {
			System.err.println("TICKETS NOT AVAILABLE");
			System.err.println("TOTAL TICKETS AVAILABLE IS :" + total_tickets);
		}
	}
}

class Mythread extends Thread {
	BookTickets b;
	String name;
	int tickets;

	public Mythread(BookTickets b, String name, int tickets) {
		super();
		this.b = b;
		this.name = name;
		this.tickets = tickets;
	}

	public void run() {
		b.booktickets(tickets, name);
	}
}

public class BookMyShow {

	public static void main(String[] args) {
		BookTickets b = new BookTickets();
		Mythread t = new Mythread(b, "HARSHA REDDY", 4);
		Mythread t1 = new Mythread(b, "RANGANATH", 4);
		Mythread t2 = new Mythread(b, "BHARGAV", 4);

		t.start();
		t1.start();
		t2.start();
	}

}

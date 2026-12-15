package com.javaFundamentals.methods.level1;

import java.util.Scanner;

public class MovieTicketBookingSystem {

	double calculateTotal(int tickets, double pricePerTicket) {
		double totalAmount = tickets * pricePerTicket;
		return totalAmount;
	}

	double applyDiscount(int tickets, double totalAmount) {
		double dis = 0;
		if (tickets > 5) {
			dis = (10.0 / 100) * totalAmount;
		}
		return dis;
	}

	void displayTicket(String name, String movieName, int tickets, double pricePerTicket) {
		if (tickets <= 0) {
			System.out.println();
			System.out.println("Invalid Ticket Count! Number of tickets must be greater than 0.");
			return;
		}

		double totalAmount = calculateTotal(tickets, pricePerTicket);
		double discount = applyDiscount(tickets, totalAmount);
		double finalAmount = totalAmount - discount;

		System.out.println();
		System.out.println("Customer Name: " + name);
		System.out.println("Movie Name: " + movieName);
		System.out.println("Number of Tickets: " + tickets);
		System.out.println("Price Per Ticket: " + pricePerTicket);
		System.out.println();
		System.out.println("Total Amount: " + totalAmount);
		System.out.println("Discount: " + discount);
		System.out.println("Final Amount: " + finalAmount);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Customer Name: ");
		String name = sc.nextLine();

		System.out.print("Enter Movie Name: ");
		String movieName = sc.nextLine();

		System.out.print("Enter Number of Tickets: ");
		int tickets = sc.nextInt();

		System.out.print("Enter Price Per Ticket: ");
		double pricePerTicket = sc.nextDouble();

		MovieTicketBookingSystem booking1 = new MovieTicketBookingSystem();
		booking1.displayTicket(name, movieName, tickets, pricePerTicket);

		sc.close();
	}
}


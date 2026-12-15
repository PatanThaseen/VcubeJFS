package com.javaFundamentals;
/*
Create a Book class with instance variables title (String) and price (double).
Write a parameterized constructor where the parameter names are identical to the instance variable names,
and write a display() method to print the book details.
*/
public class Task_10_12_26_Constructors2 {
	String title;
	double price;
	
	Task_10_12_26_Constructors2(String title,double price){
		this.title=title;
		this.price=price;
	}
	
	void display() {
		System.out.println("The title of the Book: "+this.title);
		System.out.println("The price of the Book: "+this.price);
	}
	public static void main(String[] args) {
		Task_10_12_26_Constructors2 c1=new Task_10_12_26_Constructors2("It starts with us",400);
		c1.display();
		
	}

}

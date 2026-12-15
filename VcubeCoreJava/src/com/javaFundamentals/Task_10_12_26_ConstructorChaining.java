package com.javaFundamentals;

public class Task_10_12_26_ConstructorChaining {
	String title;
	double price;
	String author;
	String desription;
	int rating;
	
	// 5 arg
	public Task_10_12_26_ConstructorChaining(String title, double price, String author, String desription, int rating) {
		this.title = title;
		this.price = price;
		this.author = author;
		this.desription = desription;
		this.rating = rating;
	}

	// four arg
	public Task_10_12_26_ConstructorChaining(String title, double price, String author, String desription) {
		this(title,price,author,desription,5);
	}
	// three arg
	public Task_10_12_26_ConstructorChaining(String title, double price, String author) {
			this(title,price,author,"Java and Mysql by Sadwika");
	}
	
	// two arg 
	public Task_10_12_26_ConstructorChaining(String title, double price) {
		this(title,price,"sadwika");
	}

	// one arg
	public Task_10_12_26_ConstructorChaining(String title) {
		this(title,1000);
	}

	// no-arg constructor
	public Task_10_12_26_ConstructorChaining() {
		this("It starts with us");
		System.out.println("no-arg constructor called");
	
	}


	public static void main(String[] args) {
		Task_10_12_26_ConstructorChaining c1=new Task_10_12_26_ConstructorChaining();
		
	}
}

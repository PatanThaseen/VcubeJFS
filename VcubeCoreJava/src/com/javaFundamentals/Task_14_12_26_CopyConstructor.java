package com.javaFundamentals;
/*
1. Create a Product class with productName and price. 
Inside the parameterized constructor and print the data by using display() method 
*/

public class Task_14_12_26_CopyConstructor {
	String productName;
	double price;
	Task_14_12_26_CopyConstructor(String productName,double price){
		this.productName=productName;
		this.price=price;
	}
	
	//copy constructor
	Task_14_12_26_CopyConstructor(Task_14_12_26_CopyConstructor obj){
		this.productName=obj.productName;
		this.price=obj.price;
	}
	
	void info() {
		System.out.println("Product Name: "+this.productName);
		System.out.println("Product price: "+this.price);
	}
	public static void main(String[] args) {
		Task_14_12_26_CopyConstructor obj1=new Task_14_12_26_CopyConstructor("Laptop",100000);
		obj1.info();
		
		Task_14_12_26_CopyConstructor obj2=new Task_14_12_26_CopyConstructor("Tablet",50000);
		obj2.info();
		
		Task_14_12_26_CopyConstructor obj3=new Task_14_12_26_CopyConstructor(obj2);
		
		obj3.info();
		
	}

}

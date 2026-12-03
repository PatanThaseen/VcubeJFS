package com.javaFundamentals.methods.level1;

public class ShoppingBillGenerator {
	double calculateTotal(double price,int quantity) {
		double total_amount=price*quantity;
		return total_amount;
	}
	
	double applyDiscount(double total_amount) {
		double dis=0;
		if(total_amount<1000) {
			System.out.println("No Discount");
		}
		else if(total_amount>1000 && total_amount<5000) {
			dis=(5.0/100)*total_amount;
		}
		else {
			dis=(10.0/100)*total_amount;
		}
		return dis;
	}
	
	void generateBill(String name,String pname,double pPrice,int quat,double price,int quantity) {
		double total_amount=calculateTotal(price, quantity);
		double discount=applyDiscount(total_amount);
		double finalAmount=total_amount-discount;
		System.out.println("Customer Name: "+name);
		System.out.println("Product Name: "+pname);
		System.out.println("Product Price: "+pPrice);
		System.out.println("Quantity: "+quat);
		System.out.println("Total Amount: "+total_amount);
		System.out.println("Discount: "+discount);
		System.out.println("Final Amount: "+finalAmount);
		
	}
	public static void main(String[] args) {
		String name="Thaseen";
		String productName="lamborghini";
		double productPrice=80000000;
		int quantity=2;
		
		ShoppingBillGenerator c1=new ShoppingBillGenerator();
		c1.generateBill(name, productName, productPrice, quantity, productPrice, quantity);
		

	}

}

package com.controlflowstatements.conditionalstatements;

import java.util.Scanner;

/*First, ask the user to choose a category (1. Veg, 2. Non-Veg). Inside each case, 
use a nested switch to let them pick one specific dish and print its final price*/

public class Task_24_12_26_Prog2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double totalBill = 0;
		String yn = "";
		do {
			System.out.println("Choose a category:");
			System.out.println("1. Starters");
			System.out.println("2. Vegetarian");
			System.out.println("3. Non-Veg");
			System.out.println("4. Desserts");
			int choise = sc.nextInt();

			switch (choise) {
			// 1. Starters
			case 1 -> {
				String starterYn = "";
				do {
					System.out.println("Welcome to Starters.. Category!!");
					System.out.println("Select 1 for veg starters");
					System.out.println("Select 2 for non-veg starters");
					int starterChoise = sc.nextInt();

					switch (starterChoise) {
					case 1 -> {
						String vsyn = "";
						do {
							double vegStatBill = 0;
							System.out.println("Veg Starters.. Items select the item u want");
							System.out.println("1. veg manchoorian");
							System.out.println("2. cheese gobi manchoorian");
							int vegStatChoise = sc.nextInt();
							switch (vegStatChoise) {
							case 1 -> {
								double vegManchoPrice = 150;
								System.out.println("Price of veg manchoorian: " + vegManchoPrice);
								System.out.println("Enter the quantity");
								int quan = sc.nextInt();
								vegStatBill += (vegManchoPrice * quan);
							}
							case 2 -> {
								double cheeseGobiManchoPrice = 150;
								System.out.println("Price of Cheese gobi manchoorian: " + cheeseGobiManchoPrice);
								System.out.println("Enter the quantity");
								int quan = sc.nextInt();
								vegStatBill += (cheeseGobiManchoPrice * quan);
							}
							default -> System.out.println("Item unavailable");
							}
							totalBill += vegStatBill;
							System.out.println(
									"Do you want to continue ordering Veg Starters?\nClick Y for Yes and N for No");
							vsyn = sc.next();
						} while (vsyn.equalsIgnoreCase("y"));
					}

					case 2 -> {
						String nvsyn = "";
						do {
							double nonvegStatBill = 0;
							System.out.println("Non-Veg Starters.. Items select the item u want");
							System.out.println("1. Chicken lolipops");
							System.out.println("2. chicken wings");
							int nonvegStatChoise = sc.nextInt();
							switch (nonvegStatChoise) {
							case 1 -> {
								double chickenLoliPrice = 150;
								System.out.println("Price of chicken Lolipops: " + chickenLoliPrice);
								System.out.println("Enter the quantity");
								int quan = sc.nextInt();
								nonvegStatBill += (chickenLoliPrice * quan);
							}
							case 2 -> {
								double chickenWingsPrice = 150;
								System.out.println("Price of chicken Wings: " + chickenWingsPrice);
								System.out.println("Enter the quantity");
								int quan = sc.nextInt();
								nonvegStatBill += (chickenWingsPrice * quan);
							}
							default -> System.out.println("Item unavailable");
							}
							totalBill += nonvegStatBill;
							System.out.println(
									"Do you want to continue ordering Non-Veg Starters?\nClick Y for Yes and N for No");
							nvsyn = sc.next();
						} while (nvsyn.equalsIgnoreCase("y"));
					}
					default -> System.out.println("Invalid starter choice!");
					}

					System.out.println(
							"Do you want to order more from Starters (Veg / Non-Veg)?\nClick Y for Yes and N for No");
					starterYn = sc.next();
				} while (starterYn.equalsIgnoreCase("y"));
			}

			// 2. Vegetarian
			case 2 -> {
				String vyn = "";
				do {
					double vegBill = 0;
					System.out.println("Welcome to veg Category!!");
					System.out.println("Enter your food item choise");
					System.out.println("1. Veg Biryani");
					System.out.println("2. Paneer Biryani");
					int vegChoise = sc.nextInt();
					switch (vegChoise) {
					case 1 -> {
						double vegBiryaniPrice = 250;
						System.out.println("Price of Veg Biryani is" + vegBiryaniPrice);
						System.out.println("Enter the quantity");
						int quan = sc.nextInt();
						vegBill = vegBill + vegBiryaniPrice * quan;
					}
					case 2 -> {
						double paneerBiryaniPrice = 250;
						System.out.println("Price of Paneer Biryani is" + paneerBiryaniPrice);
						System.out.println("Enter the quantity");
						int quan = sc.nextInt();
						vegBill = vegBill + paneerBiryaniPrice * quan;
					}
					default -> System.out.println("Entered item is un-available");
					}
					totalBill += vegBill;
					System.out.println("Do you want to continue ordering Veg items \n click Y for Yes and N for no");
					vyn = sc.next();
				} while (vyn.equalsIgnoreCase("y"));

			}

			// 3. Non-Vegetarian
			case 3 -> {
				String nvyn = "";
				do {
					double nonVegBill = 0;
					System.out.println("Welcome to Non-veg Category!!");
					System.out.println("Enter your food item choise");
					System.out.println("1. Chicken Dum Biryani");
					System.out.println("2. Mutton Biryani");
					int nonVegChoise = sc.nextInt();
					switch (nonVegChoise) {
					case 1 -> {
						double cdbPrice = 350;
						System.out.println("Price of Chicken Dum Biryani is" + cdbPrice);
						System.out.println("Enter the quantity");
						int quan = sc.nextInt();
						nonVegBill = nonVegBill + cdbPrice * quan;
					}
					case 2 -> {
						double mbPrice = 550;
						System.out.println("Price of Mutton Biryani is" + mbPrice);
						System.out.println("Enter the quantity");
						int quan = sc.nextInt();
						nonVegBill = nonVegBill + mbPrice * quan;
					}
					default -> System.out.println("Entered item is un-available");
					}
					totalBill += nonVegBill;
					System.out
							.println("Do you want to continue ordering Non-Veg items \n click Y for Yes and N for no");
					nvyn = sc.next();
				} while (nvyn.equalsIgnoreCase("y"));

			}
			// 4. Desserts
			case 4 -> {
				String dyn = "";
				do {
					double dessertBill = 0;
					System.out.println("Welcome to Desserts Category!!");
					System.out.println("Enter your dessert choice:");
					System.out.println("1. Gulab Jamun");
					System.out.println("2. Double Ka Meetha");
					System.out.println("3. Apricot Delight");
					int dessertChoise = sc.nextInt();
					switch (dessertChoise) {
					case 1 -> {
						double gulabPrice = 100;
						System.out.println("Price of Gulab Jamun is: " + gulabPrice);
						System.out.println("Enter the quantity:");
						int quan = sc.nextInt();
						dessertBill += (gulabPrice * quan);
					}
					case 2 -> {
						double dkmPrice = 140;
						System.out.println("Price of Double Ka Meetha is: " + dkmPrice);
						System.out.println("Enter the quantity:");
						int quan = sc.nextInt();
						dessertBill += (dkmPrice * quan);
					}
					case 3 -> {
						double apricotPrice = 180;
						System.out.println("Price of Apricot Delight is: " + apricotPrice);
						System.out.println("Enter the quantity:");
						int quan = sc.nextInt();
						dessertBill += (apricotPrice * quan);
					}
					default -> System.out.println("Entered item is unavailable");
					}
					totalBill += dessertBill;
					System.out.println("Do you want to continue ordering Desserts?\nClick Y for Yes and N for No:");
					dyn = sc.next();
				} while (dyn.equalsIgnoreCase("y"));
			}

			default -> System.out.println("Invalid Category Choice! Please select 1 to 4.");
			}

			System.out.println("Do you want to continue ordering items click Y for Yes and N for No!!");
			yn = sc.next();

		} while (yn.equalsIgnoreCase("y"));

		// Final Bill Generation
		double gst = totalBill * 0.05; // 5% Restaurant GST
		double finalPayable = totalBill + gst;

		System.out.println("\n############################################");
		System.out.println(" FINAL BILL ");
		System.out.println("#############################################");
		System.out.println("Item Total : Rs " + totalBill);
		System.out.println("GST (5%) : Rs " + gst);
		System.out.println("---------------------------------------------");
		System.out.println("Grand Total : Rs " + finalPayable);
		System.out.println("#############################################");
		System.out.println("Thank you for ordering! Visit again!");

	}

}











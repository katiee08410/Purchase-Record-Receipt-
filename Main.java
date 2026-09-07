import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		// Variable Declarations		
		String item1;
		String item2;
		String item3;
		String item4;
		String item5;
		
		double price1;
		double price2;
		double price3;
		double price4;
		double price5;
		
		int discount;
		int taxRate;
		
		// Scanner Declaration and Initialization
		Scanner scan = new Scanner(System.in);
	
		//Header 1
		System.out.println("\t ---=== SHOPPING CART TOTALIZER ===--- \t");
		
		//User Input. Item Name, Price, Discount, Tax Rate
		System.out.print("Enter Item 1 name:");
			item1 = scan.nextLine();
		System.out.print("Enter Item 1 price:");
			price1 = scan.nextDouble();
			scan.nextLine();
	
		System.out.print("Enter Item 2 name:");
			item2 = scan.nextLine();
		System.out.print("Enter Item 2 price:");
			price2 = scan.nextDouble();
			scan.nextLine();
			
		System
		.out.print("Enter Item 3 name:");
			item3 = scan.nextLine();
		System.out.print("Enter Item 3 price:");
			price3 = scan.nextDouble();
			scan.nextLine();
			
		System.out.print("Enter Item 4 name:");
			item4 = scan.nextLine();
		System.out.print("Enter Item 4 price:");
			price4 = scan.nextDouble();
			scan.nextLine();
			
		System.out.print("Enter Item 5 name:");
			item5 = scan.nextLine();
		System.out.print("Enter Item 5 price:");
			price5 = scan.nextDouble();	
			scan.nextLine();
		System.out.print("Enter discount percentage:");
			discount = scan.nextInt();
			scan.nextLine();
			
		System.out.print("Enter Tax rate percentage:");
			taxRate = scan.nextInt();	
			scan.nextLine();
			
		
		//Header Receipt	
		System.out.println();
		System.out.println("-------=== RECEIPT ===-------");
		
		// Display Item Details		
		System.out.printf("%-20s  PHP: %.2f%n", item1, price1);
		System.out.printf("%-20s  PHP: %.2f%n", item2, price2);
		System.out.printf("%-20s  PHP: %.2f%n", item3, price3);
		System.out.printf("%-20s  PHP: %.2f%n", item4, price4);
		System.out.printf("%-20s  PHP: %.2f%n", item5, price5);
		
		System.out.println();

		// Calculations and Order Summary
		Double subtotal = price1 + price2 + price3 + price4 + price5;
			System.out.printf("Subtotal: ........... PHP: %.2f%n", subtotal);

		Double discountAmount = subtotal * ( discount / 100.0);
			System.out.printf("Discount "+ "("+discount +"%%"+")"+":" + " ...... PHP: %.2f%n", discountAmount);

		Double afterDiscount = subtotal - discountAmount;
			System.out.printf("After Discount: ..... PHP: %.2f%n", afterDiscount);

		Double taxAmount = afterDiscount * ( taxRate / 100.0);
			System.out.printf("Tax Amount "+ "("+taxRate +"%%"+")"+":" + " .... PHP: %.2f%n", taxAmount);

		System.out.println();
		
		//Final total
		Double finalTotal = afterDiscount + taxAmount;
			System.out.printf("Final Total: ........ PHP:%.2f%n", finalTotal);
		
			System.out.println("---------------------------------");
			System.out.println("\t Thank You \t");

	}

}

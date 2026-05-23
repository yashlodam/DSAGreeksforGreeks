package If_Else;

import java.util.Scanner;

public class ProfitLoss {

	public static void main(String[] args) {
		/* If cost price and selling price of an item is input through the keybord
		 * write a program to determine wheather the seller has made profit or incurred loss or
		 * no profit no loss also determine how much profit he made or loss he incurred.
		 * 
	          */
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a cost price :");
		double costPrice = sc.nextDouble();
		System.out.println("Enter a selling price");
		double sellingPrice = sc.nextDouble();
		
		double profit = sellingPrice - costPrice;
		if(sellingPrice>costPrice) {
			System.out.println("The profit is :"+profit);
		}
		else if(sellingPrice < costPrice) {
			System.out.println("The loss is :"+(costPrice-sellingPrice));
		}
		else {
			System.out.println("There is no profit & no loss ");
		}

	}

}

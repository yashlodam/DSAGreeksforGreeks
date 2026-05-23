package If_Else;

import java.util.Scanner;

public class MultipleConditionUsingAndOr {

	public static void main(String[] args) {
		// Take a positive integer input and tell if it is four digit number or not
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number :");
		int n = sc.nextInt();
		
		if(n>999 && n<10000) {
			System.out.println("The number is four digit");
		}
		else {
			System.out.println("Not a four digit number");
		}
	}

}

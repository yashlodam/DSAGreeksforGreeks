package If_Else;

import java.util.Scanner;

public class GreatestOfTheme {

	public static void main(String[] args) {
		
		// Take 3 positive integer input and print greatest of theme
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Enter first num :");
		int a = sc.nextInt();
		
		System.out.println("Enter second num :");
		int b = sc.nextInt();
		
		
		System.out.println("Enter third num :");
		int c = sc.nextInt();
		
		if(a>=b && a>=c) {
			System.out.println("The first number is greater"+a);
		}
		else if(b>=a && b>=c) {
			System.out.println("The second number is greater :"+b);
		}
		else {
			System.out.println("The third number is greater :"+c);
		}

	}

}

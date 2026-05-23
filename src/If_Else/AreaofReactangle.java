package If_Else;

import java.util.Scanner;

public class AreaofReactangle {

	public static void main(String[] args) {
		// Take length and breadth of reactangle as input and write a program to find area of reactangle greater than perimeters
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter length :");
		int l = sc.nextInt();
		
		System.out.println("Enter breadth :");
		int b = sc.nextInt();
		
		int aor = l*b;
		
		int perimiters = 2 * (l+b);
		
		if(aor>perimiters) {
			System.out.println("The area of rectangle is greater than  perimiters ");
		}
		
		
		

	}

}

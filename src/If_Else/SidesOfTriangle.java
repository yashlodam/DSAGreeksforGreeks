package If_Else;

import java.util.Scanner;

public class SidesOfTriangle {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a first side :");
		int a = sc.nextInt();
		
		System.out.println("Enter a second side :");
		int b = sc.nextInt();

		System.out.println("Enter a third side :");
		int c = sc.nextInt();
		
		if(a+b > c && a+c > b && b+c > a) {
			System.out.println("This is valid triangle");
		}
		else System.out.println("Not valid triangle");

		

	}

}

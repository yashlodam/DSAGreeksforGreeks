package If_Else;

import java.util.Scanner;

public class EvenOdd {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a positive integer number :");
		int num = sc.nextInt();
		if(num%2==0) {
			System.out.println("The Number is Even ");
			System.out.println("I am placed in It company as a software developer");
		}
		else {
			System.out.println("The Number is Odd");
		}
		

	}

}

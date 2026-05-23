package If_Else;

import java.util.Scanner;

public class Divisibleby {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a positive number ");
		int n = sc.nextInt();
		if(n%5==0 && n%3==0) {
			System.out.println("Number is divisible by both 3 and 5");
		}
		if(n%5==0) {
			System.out.println("Number is divisible by 5");
		}
		if(n%3==0) {
			System.out.println("Number is divisible by 3");
		}
		

	}

}

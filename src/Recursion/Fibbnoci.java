package Recursion;

import java.util.Scanner;

public class Fibbnoci {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		System.out.print(fibbo(n));
		

	}

	private static int fibbo(int n) {
		if(n==0 || n==1) {
			return n;
		}
		return fibbo(n-1)+fibbo(n-2);
		
	}

}

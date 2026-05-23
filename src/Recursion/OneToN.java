package Recursion;

import java.util.Scanner;

public class OneToN {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		Print(1,n);

	}

	private static void Print(int x, int n) {
	       if(x>n) return;
	       
	       System.out.print(x+" ");
	       
	       Print(x+1,n);
		
	}

}

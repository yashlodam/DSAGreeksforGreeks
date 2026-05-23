package Recursion;

import java.util.Scanner;

public class Increasing {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		Dec(n);
		System.out.println();
		Inc(n);

	}

	private static void Dec(int n) {
		if(n==0) return;
		System.out.print(n+" ");
		Dec(n-1);
		
	}

	private static void Inc(int n) {
		if(n==0) return;
		Inc(n-1);
		System.out.print(n+" ");
		
	}

}

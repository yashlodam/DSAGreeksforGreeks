package Loops;

import java.util.Scanner;

public class Sequence {

	public static void main(String[] args) {
		//Take 'n' as input from user and print the following sequence
		
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		for(int i=1;i<=n;i++) {
			System.out.println(i);
			System.out.println(n--);
		}
		

	}

}

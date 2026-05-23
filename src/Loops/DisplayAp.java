package Loops;

import java.util.Scanner;

public class DisplayAp {

	public static void main(String[] args) {
		// Display this AP - 2,5,8,11... upto n
		//Formula an = a+(n-1)d = 2+(n-1)3 = 2+3n-3 = 3n-1
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		for(int i=2;i<=(3*n-1);i=i+3) {
			System.out.println(i);  
		}
		

	}

}

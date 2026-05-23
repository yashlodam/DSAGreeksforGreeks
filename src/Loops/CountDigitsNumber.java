package Loops;

import java.util.Scanner;

public class CountDigitsNumber {

	public static void main(String[] args) {
		//Count digits of a numebr;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a positive inteer number :");
		int num = sc.nextInt();
		int count = 0;
		while(num>0) {
			num = num/10;
			count++;
		}
		System.out.println("The count of digit of number is :"+count);
		

	}

}

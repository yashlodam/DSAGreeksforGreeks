package Loops;

public class SumofDigits {

	public static void main(String[] args) {
		// Print sum of digits of a numbers
		int n = 56142;
		int sumOfdigits = 0;
		while(n>0) {
			int lastdigit = n%10;
			sumOfdigits += lastdigit;
			n = n/10;
		}
		System.out.println("The Sum of digits is :"+sumOfdigits);
		

	}

}

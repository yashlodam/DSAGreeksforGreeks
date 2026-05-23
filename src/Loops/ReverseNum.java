package Loops;

public class ReverseNum {

	public static void main(String[] args) {
		// Reverse Numbers
		
		int num = 1428;
		int reverse = 0;
		while(num>0) {
			int lastdigit = num%10;
			reverse = reverse*10 +lastdigit;
			num = num/10;
		}
		System.out.println("The Reverse Number is :"+reverse);

	}

}

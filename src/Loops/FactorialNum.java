package Loops;

public class FactorialNum {

	public static void main(String[] args) {
		//Factorial of a number
		int n = 5;
		int fact = 1;
		int i=1;
		while(i<=n) {
			fact = fact*i;
			i++;
		}
		
		System.out.println(fact);
	}

}

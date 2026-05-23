package Loops;

public class CompositeNumber {

	public static void main(String[] args) {
	//Composite number is those number which divisble by itself and 1 and another number is called
		
	// WAP to check if given number is composite or not
//Prime number or not 
	// using Math.sqrt(n)
		int n = 60;
		boolean x = true;
		for(int i=2;i<=n-1;i++) {
			if(n%i==0) {
				x = false;
				break;
			}
		}
		if(n==1) System.out.println("Neither Prime nor Composite");
		else if(x) {
			System.out.println("The given number is Prime number :"+n);
		}
		else {
			System.out.println("The given number is Composite number :"+n);
		}

	}

}

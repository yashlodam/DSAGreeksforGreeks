package Recursion;


public class Apna {
	
	

	public static void main(String[] args) {
		
		int n = 15;
		int i=0;
		int first = 0;
		int second = 1;
		while(i<=n) {
			System.out.print(first+" ");
			
			int c = first+second;
			first = second;
			second = c;
			i++;
		}
				

	}

	
	
	
	
}

package Patterns;

public class Alphas {

	public static void main(String[] args) {
		int a = 96;
		int b = 65;
		
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=4;j++) {
				if(i%2 !=0) {
				System.out.print((char) (96+i));
				}
				else {
					System.out.print((char) (64+i));
				}
			}
			
			
			System.out.println();
			
		}
		
	}

}

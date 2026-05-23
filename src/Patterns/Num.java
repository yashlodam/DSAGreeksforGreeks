package Patterns;

public class Num {

	public static void main(String[] args) {
		// Print the given number pattern 
		
//		for(int i=1;i<=4;i++) {
//			for(int j=1;j<=4;j++) {
//				System.out.print(j+" ");
//			}
//			System.out.println();
//		}
		int n = 4;

		for (int i = 1; i <= n; i++) {
		    for (int ch = 97; ch < 97 + n; ch++) {
		        System.out.print((char) ch + " ");
		    }
		    System.out.println();
		}

	}

}

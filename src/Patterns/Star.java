package Patterns;

public class Star {

	public static void main(String[] args) {
		// cross  X pattern
		
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=5;j++) {
				if((j==i || j==6-i)) {
					System.out.print("*");
				}
				System.out.print(" ");
			}
			System.out.println();
		}

	}

}

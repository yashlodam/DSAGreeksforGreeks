package Patterns;

public class AlphaT2 {

	public static void main(String[] args) {
		int a = 65;
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=4;j++) {
				if(j<=i) {
					System.out.print((char) a);
				}
				else {
					System.out.print(" ");
				}
			}
			a++;
			System.out.println();
		}

	}

}

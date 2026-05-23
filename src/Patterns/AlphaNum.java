package Patterns;

public class AlphaNum {

	public static void main(String[] args) {
		
		for(int i=1;i<=6;i++) {
			int b = 65;
			for(int j=1;j<=i;j++) {
				if(i%2 !=0) {
					System.out.print(j);
				}
				else {
					System.out.print((char) b++);
				}
			}
			System.out.println();
		}

	}

}

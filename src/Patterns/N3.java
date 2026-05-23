package Patterns;

public class N3 {

	public static void main(String[] args) {
		
		for(int i=1;i<=4;i++) {
			int a = 1;
			for(int j=1;j<=i;j++) {
				System.out.print(a);
				a=a+2;
			}
			a = 1;
			System.out.println();
		}

	}

}

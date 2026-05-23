package Patterns;

public class P5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 65;
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=4;j++) {
				if(j>=5-i) {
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
 
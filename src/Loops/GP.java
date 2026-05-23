package Loops;

public class GP {

	public static void main(String[] args) {
		
		//Display this GP -1,2,4,8,...upto 'n' terms
		int n = 10;
		int a = 1, r=2;
		for(int i=1;i<=n;i++) {
			System.out.println(a);
			a *= r;
		}

	}

}

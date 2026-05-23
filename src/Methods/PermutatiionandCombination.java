package Methods;

import java.util.Scanner;

public class PermutatiionandCombination {
	
	public static int Combination(int n,int r) {
		//for factorial 
		int fact = 1;
		for(int i=1;i<=n;i++) {
			fact *=i;
		}
		int ra = 1;
		for(int i=1;i<=r;i++) {
			ra *=i;
		}
		int nminu = 1;
		for(int i=1;i<=n-r;i++) {
			nminu *=i;
		}
		
		return (fact/(ra*nminu));
	}
	public static int Permituation(int n,int r) {
		int fact = 1;
		for(int i=1;i<=n;i++) {
			fact *=i;
		}
		int ra = 1;
		for(int j=1;j<=n-r;j++) {
			ra *=j;
		}
		
		return (fact/ra);
	}

	public static void main(String[] args) {
		// combination = n!/r!*(n-r)!
		//permutation = n!/(n-r)!
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int r = sc.nextInt();
		
		int combination = Combination(n,r);
		System.out.println("The Combination is :"+combination);
		int permituation = Permituation(n,r);
		System.out.println("The permituation is :"+permituation);
		

	}

}

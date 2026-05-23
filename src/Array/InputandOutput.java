package Array;

import java.util.Scanner;

public class InputandOutput {

	public static void main(String[] args) {
		
//		int[] arr = {5,-8,2,67,43,-97};
//		for(int i=0;i<arr.length;i++) {
//			System.out.print(arr[i]+" ");
//		}
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array :");
	    int n = sc.nextInt();
	    
	    int[] arr = new int[n];
	    for(int i=0;i<arr.length;i++) {
	    	arr[i] = sc.nextInt();
	    }
	    for(int i=0;i<arr.length;i++) {
	    	System.out.print(arr[i]+" ");
	    }
		
		

	}

}

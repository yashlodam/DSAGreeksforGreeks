package TwoDArray;

import java.util.Scanner;

public class BasicInputOutput {

	public static void main(String[] args) {
		//Output and Input in 2D Array
		Scanner sc = new Scanner(System.in);
		int[][] arr = new int[3][4];
		int sum = 0;
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[0].length;j++) {
				arr[i][j] = sc.nextInt();
				
			}
		}
		
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[0].length;j++) {
				if(i==0) {
					sum += arr[i][j];
				}
			}
		}
		System.out.println("The sum of 2d array is :"+sum);
		

	}

}

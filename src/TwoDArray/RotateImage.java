package TwoDArray;

public class RotateImage {

	public static void main(String[] args) {
		// Rotate by 90 degree
		
		int[][] arr = {{2,8,3,4},{7,2,1,6},{5,5,4,1},{3,1,8,2}};
		
		for(int i=0;i<arr.length;i++) {
			for(int j = i+1;j<arr[0].length;j++) {
				int temp = arr[i][j];
				arr[i][j] = arr[j][i];
				arr[j][i] = temp;
			}
		}
		
		for(int i=0;i<arr.length;i++) {
			
			int j=0;
			int k = arr[0].length-1;
			while(j<k) {
				int temp = arr[i][k];
				arr[i][k] = arr[i][j];
				arr[i][j] = temp;
				j++;
				k--;
			}
		}
		
		for(int[] ele:arr) {
			for(int a :ele) {
				System.out.print(a+" ");
			}
			System.out.println();
		}

	}

}

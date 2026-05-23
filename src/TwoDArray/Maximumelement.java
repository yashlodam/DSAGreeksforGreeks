package TwoDArray;

public class Maximumelement {

	public static void main(String[] args) {
		// Find the maximum element in given 2d array.
		
		int[][] arr = {{1,3,2,4},{5,6,7,8},{9,10,12,13}};
		
		int max = Integer.MIN_VALUE;
		
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[0].length;j++) {
				if(max<arr[i][j]) {
					max = arr[i][j];
				}
			}
		}
		
		System.out.println("The maximum element in given 2d array is :"+max);

	}

}

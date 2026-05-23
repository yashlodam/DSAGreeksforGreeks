package TwoDArray;

public class Findtheminimum {

	public static void main(String[] args) {
		// Find the minimum element out of all the maximum element of each row
		
		int[][] arr = {{2,8,3,4,7},{7,2,1,6,3},{5,5,4,1,4},{3,1,8,2,6}};
		
		int min = Integer.MAX_VALUE;
		for(int i=0;i<arr.length;i++) {
			int currMax = 0;
			for(int j=0;j<arr[0].length;j++) {
				if(currMax<=arr[i][j]) {
					currMax = arr[i][j];
				}
			}
			if(min>currMax) {
				min = currMax;
			}
		}
		
		System.out.println("The minimum element out of all the maximum element of each row is :"+min);

	}

}

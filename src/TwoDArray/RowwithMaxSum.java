package TwoDArray;

public class RowwithMaxSum {

	public static void main(String[] args) {
		// Find the row with maximum sum
		
		int[][] arr = {{1,3,2,4},{5,6,7,8},{9,10,12,13}};
		int maxidx = 0;
		int sum = Integer.MIN_VALUE;

		for(int i=0;i<arr.length;i++) {
			int currsum = 0;
			for(int j=0;j<arr[0].length;j++) {
				currsum += arr[i][j];
			}
			if(sum<currsum) {
				sum = currsum;
				maxidx = i;
			}

		}
		System.out.println("The maximum sum row with index is :"+maxidx);

	}

}

package Array;

public class MaxSubarraySum {

	public static void main(String[] args) {
		//
		
         int[] arr = {1,-2,6,-1,3};
		
		int maxSum = Integer.MIN_VALUE;
		int currSum = 0;
		
		for(int i=0;i<arr.length;i++) {
			
			for(int j = i;j<arr.length;j++) {
				int start = i;
				int end = j;
				currSum = 0;
				
				for(int k=start;k<=end;k++) {
					currSum += arr[k];
				}
				if(maxSum<currSum) {
					maxSum = currSum;
				}
				
				
			}
			
		}
		
		System.out.println("max sum = "+maxSum);


	}

}

package BinarySearchTechnique;

public class FirstOccurence {
	
	public static void main(String []args) {
		
		int[] arr = {0,1,1,1,1,2,5,8,22};
		
		System.out.println(FirstOc(arr,1));
	}

	private static int FirstOc(int[] arr, int k) {
		
		int start=0, end=arr.length-1;
		int ans = -1;
		
		while(start<=end) {
			int mid = start+(end-start)/2;
			
			if(arr[mid]==k) {
				ans = mid;
				end = mid-1;
				
			}
			else if(arr[mid]<k) {
				start = mid+1;
			}
			else {
				end = mid-1;
			}
		}
		
		return ans;
		
	}

}

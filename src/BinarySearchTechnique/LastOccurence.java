package BinarySearchTechnique;

public class LastOccurence {

	public static void main(String[] args) {
		int[] arr = {0,1,1,1,1,2,5,8,22};
		
		System.out.println(LasttOc(arr,1));
	}
	
        private static int LasttOc(int[] arr, int k) {
		
		int start=0, end=arr.length-1;
		int ans = -1;
		
		while(start<=end) {
			int mid = start+(end-start)/2;
			
			if(arr[mid]==k) {
				ans = mid;
				start = mid+1;
				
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



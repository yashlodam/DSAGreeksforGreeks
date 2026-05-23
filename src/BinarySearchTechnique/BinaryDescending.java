package BinarySearchTechnique;

public class BinaryDescending {

	public static void main(String[] args) {
		
		// Search the element in descending order
		
		int[] arr = {30,29,23,22,20,14,12,9,8,7,4,3,1,0};
		
		System.out.println(SearchEle(arr,8));
		
		

	}

	private static int SearchEle(int[] arr, int k) {
		
		int start = 0, end = arr.length-1;
		
		while(start<=end) {
			int mid = start+(end-start)/2;
			
			if(arr[mid]==k) {
				return mid;
			}
			else if(arr[mid]<k) {
				end = mid-1;
			}
			else {
				start = mid+1;
			}
		}
		
		return -1;
		
	}

}

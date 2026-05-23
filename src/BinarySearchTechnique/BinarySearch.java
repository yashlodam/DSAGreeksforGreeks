package BinarySearchTechnique;

public class BinarySearch {

	public static void main(String[] args) {
		int arr[] = {-76,-4,9,28,47,49,510,9911,99999};
		
		int target = 510;
		
		System.out.println(fond(arr,target));		

	}

	private static int fond(int[] arr, int target) {
		int start = 0;
		int end = arr.length-1;
		
		while(start<=end) {
			int mid = (start+end)/2;
			
			if(arr[mid]==target) {
				return mid;
			}
			else if(arr[mid]>target) {
				end = mid-1;
			}
			else {
				start = mid+1;
			}
		}
		return -1;

		
	}

}

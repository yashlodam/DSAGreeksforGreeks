package Sorting;

public class CheckArrayIsSorted {

	public static void main(String[] args) {
		
		int[] arr = {-1,0,-3,2};
		
		System.out.println(isSorted(arr,arr.length-1));
	}

	private static boolean isSorted(int[] arr, int n) {
		boolean isSort = false;
		for(int i=0;i<=n-1;i++) {
			if(arr[i]<=arr[i+1]) {
				isSort = true;
			}
			else {
				isSort = false;
				return isSort;
				
			}
		}
		return isSort;
		
	}

}

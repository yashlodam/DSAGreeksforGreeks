package Sorting;

public class TwoSum {

	public static void main(String[] args) {
		int[] arr = {7,1,4,3,8,7};
		
		int n = arr.length;
		
//		for(int i=0;i<n-1;i++) {
//			for(int j=0;j<n-1-i;j++) {
//				if(arr[j]>arr[j+1]) {
//					int temp = arr[j];
//					arr[j] = arr[j+1];
//					arr[j+1] = temp;
//				}
//			}
//		}
		
		
		for(int i=0;i<n-1;i++) {
			int min = i;
			for(int j=i+1;j<n;j++) {
				if(arr[min]>arr[j]) {
					min = j;
				}
			}
			// swap 
			int temp = arr[min];
			arr[min] = arr[i];
			arr[i] = temp;
		}
		for(int ele:arr) {
			System.out.print(ele+" ");
		}

	}

}

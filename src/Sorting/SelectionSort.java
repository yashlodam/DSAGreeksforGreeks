package Sorting;

public class SelectionSort {

	public static void main(String[] args) {
		
		int[] arr = {5,-2,6,7,2,0,7,2};
		int n = arr.length;
		
		
		for(int i=0;i<n-1;i++) {
			int minpos = i;
			
			for(int j=i+1;j<n;j++) {
				if(arr[minpos]>arr[j]) {
					minpos = j;
				}
			}
			//Swap
			
			int temp = arr[minpos];
			arr[minpos] = arr[i];
			arr[i] = temp;
		}
		print(arr);
	}
	
	
	
	
	
     private static void print(int[] arr) {
		
		for(int ele: arr) {
			System.out.print(ele+" ");
		}
		System.out.println();
		
	  }
  

}

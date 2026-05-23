package Sorting;

public class InsertionSort {

	public static void main(String[] args) {
		
		//Insertion sort there are two part sorted and unsorted 
		
		int[] arr = {20,30,202,15,0,12,4,6,9,32,30,5,-3,-2,-1,0};
		
		for(int i=1;i<arr.length;i++) {
			int j = i;
			
			while(j>0 && arr[j]<arr[j-1]) {
				int temp = arr[j];
				arr[j] = arr[j-1];
				arr[j-1] = temp;
				
				j--;
			}
		}
		for(int ele: arr) {
			System.out.print(ele+" ");
		}

	}

}

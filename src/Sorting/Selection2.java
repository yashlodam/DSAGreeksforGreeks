package Sorting;

public class Selection2 {

	public static void main(String[] args) {
		
		int[] arr = {8,4,1,9,-3,6,5};
		int n = arr.length;
		
		for(int i = n-1;i>0;i--) {
			
			int maxpos = i;
			for(int j = i-1;j>=0;j--) {
				if(arr[maxpos]<arr[j]) {
					maxpos = j;
				}
			}
			//swap 
			
			int temp = arr[maxpos];
			arr[maxpos] = arr[i];
			arr[i] = temp;
		}
		
		for(int ele : arr) {
			System.out.print(ele+" ");
		}


	}
	
	
}

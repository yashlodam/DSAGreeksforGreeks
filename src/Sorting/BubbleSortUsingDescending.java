package Sorting;

public class BubbleSortUsingDescending {

	public static void main(String[] args) {
		
		int[] arr = {3,5,1,4,2,0};
		int n = arr.length;
		
		for(int i = n-1;i>=0;i--) {
			
			for(int j=n-1-i;j>0;j--) {
				if(arr[j]>arr[j-1]) {
					int temp = arr[j];
					arr[j] = arr[j-1];
					arr[j-1] = temp;
				}
			}
		}
		
		for(int ele: arr) {
			System.out.print(ele+" ");
		}

	}

}

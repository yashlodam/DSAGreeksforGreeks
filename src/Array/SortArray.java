package Array;

import java.util.Arrays;

public class SortArray {

	public static void main(String[] args) {
		//Built In methods
		
		int[] arr = {4,1,7,5,-3,10,2};
		Arrays.sort(arr);
		
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}

	}

}

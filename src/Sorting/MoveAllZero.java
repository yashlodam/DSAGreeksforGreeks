package Sorting;

public class MoveAllZero {

	public static void main(String[] args) {
		// Move all zeros to end
		
		int[] arr = {1,0,-2,3,0,4,8,0,10,12};
		
		int i= 0;
		int j = 0;
		while(i<arr.length) {
			if(arr[i] !=0) {
				arr[j] = arr[i];
				j++;
			}
			i++;
		}
		while(j<arr.length) {
			arr[j] = 0;
			j++;
		}
		
		for(int ele :arr) {
			System.out.print(ele+" ");
		}

		
		

	}

}

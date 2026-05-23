package Array;

public class Subarray {
	
	
	public static void main(String[] args) {
		
		// What is Subarray ? means a continues part of arrays;
		
		int[] arr = {1,-2,6,-1,3};
		
		for(int i=0;i<arr.length;i++) {
			
			for(int j = i;j<arr.length;j++) {
				int start = i;
				int end = j;
				
				for(int k=start;k<=end;k++) {
					System.out.print(arr[k]+"");
				}
				System.out.println();
				
			}
			System.out.println();
		}
	}
}

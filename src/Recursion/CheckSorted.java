package Recursion;

public class CheckSorted {

	public static void main(String[] args) {
		
		int[] arr = {1,2,3,4,5};
		System.out.print(Checkis(arr,0));

	}

	private static boolean Checkis(int[] arr,int i) {
		
		if(i==arr.length-1) {
			return true;
		}
		
		if(arr[i]>arr[i+1]) {
			return false;
		} 
		
		
		return Checkis(arr,i+1);
		
	}

}

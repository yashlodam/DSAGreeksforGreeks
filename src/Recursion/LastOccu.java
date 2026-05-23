package Recursion;

public class LastOccu {

	public static void main(String[] args) {
		
		int[] arr = {8,3,5,9,5,10,2,0,3};
		
		System.out.println(LastO(arr,arr.length-1,5));

	}

	private static int LastO(int[] arr, int i,int key) {
		if(i==0) return -1;
		if(arr[i]==key) {
			return i;
		}
		
		return LastO(arr,i-1,key);
		
	}

}

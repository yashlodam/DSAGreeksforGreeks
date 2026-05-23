package Recursion;

public class FirstOcc {

	public static void main(String[] args) {
	  //WAF to find the first occurence of an element in array
		
		int[] arr = {8,3,6,5,9,5,10,2,5,3};
		
		System.out.println(FirstO(arr,0,5));
		
	}

	private static int FirstO(int[] arr, int i,int key) {
		if(i==arr.length-1) return -1;
		if(arr[i]==key) {
			return i;
		}
		
		return FirstO(arr,i+1,key);
		
	}

}

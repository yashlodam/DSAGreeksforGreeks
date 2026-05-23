package Array;

public class PassingArrayToMethods {
	
	public static void print(int[] arr) {
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
	}

	public static void main(String[] args) {
		
		int[] arr = {20,30,50,60,10};
		print(arr);

	}

}

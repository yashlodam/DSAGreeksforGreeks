package Array;

public class MissinginArray {
	
	public static int missingEle(int[] arr,int n) {
          int sum = n*(n+1)/2;
		
		int arraySum = 0;
		for(int ele: arr) {
			arraySum += ele;
		}
		return sum-arraySum;
	}
	public static void main(String[] args) {
		int arr[] = {1,2,3,5};
		int n = arr.length;
		System.out.println("The missing element in array is :"+missingEle(arr,n+1));
		
		

	}

}

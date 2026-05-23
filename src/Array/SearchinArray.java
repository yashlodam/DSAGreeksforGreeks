package Array;

public class SearchinArray {
	
	public static boolean ElementExist(int[] arr,int key) {
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==key) {
				return true;
			}
		}
		return false;
	}

	public static void main(String[] args) {
		
		int[] arr = {20,30,55,30,40,44,96};
		System.out.println(ElementExist(arr,44));
		

	}

}

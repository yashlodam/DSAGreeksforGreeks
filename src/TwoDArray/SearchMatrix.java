package TwoDArray;

public class SearchMatrix {

	public static void main(String[] args) {
		// 
		
  int[][] arr = {{1,4,7,11,15},{2,5,8,12,19},{3,6,9,16,22},{10,13,14,17,24},{18,21,23,26,30}};
		
		System.out.println(searchMatrix(arr,1));

	}

	private static boolean searchMatrix(int[][] arr,int target) {
		
		
		int i=0, j=arr[0].length-1;
		
		while(i<=j) {
			if(arr[i][j]==target) {
				return true;
			}
			else if(arr[i][j]<target) {
				i++;
			}
			else if(arr[i][j]>target) {
				j--;
			}
		}
		
		
		
		
		return false;
		
	}

}

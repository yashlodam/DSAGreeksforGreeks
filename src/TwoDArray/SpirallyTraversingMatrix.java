package TwoDArray;

import java.util.ArrayList;

public class SpirallyTraversingMatrix {

	public static void main(String[] args) {
		// Spirally Traversing a Matrix
		
		int[][] arr = {{1,2,3,4,5,6},{7,8,9,10,11,12},{13,14,15,16,17,18},{19,20,21,22,23,24},{25,26,27,28,29,30}};
		
		System.out.println(spirallYTravers(arr));
		
	}

	private static ArrayList<Integer>  spirallYTravers(int[][] arr) {
		
		ArrayList<Integer> ans = new ArrayList<>();
		int m = arr.length;
		int n = arr[0].length;
		
		int firstRow = 0, lastRow = m-1;
		int firstCol = 0, lastCol = n-1;
		
			
		while(firstRow<=lastRow && firstCol<=lastCol) {
			
			//right
			for(int i=firstCol;i<=lastCol;i++) {
				ans.add(arr[firstRow][i]);
			}
			firstRow++;
			
			if(firstRow>lastRow || firstCol>lastCol) break;
			
			//down
			for(int i=firstRow;i<=lastRow;i++) {
				ans.add(arr[i][lastCol]);
			}
			lastCol--;
			
			if(firstRow>lastRow || firstCol>lastCol) break;
			// left

			for(int i=lastCol;i>=firstCol;i--) {
				ans.add(arr[firstRow][i]);
			}
			  lastRow--;
			  
			  //up
			  if(firstRow>lastRow || firstCol>lastCol) break;

			for(int i=lastRow;i>=firstRow;i--) {
				ans.add(arr[i][firstCol]);
			}
			firstCol++;

		}

		
		return ans;
		
	}

}

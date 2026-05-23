package TwoDArray;

public class MatrixMultiplication {

	public static void main(String[] args) {
		
		int[][] a = {{1,2},{2,1}};
		int[][] b = {{2,0},{-1,3}};
		
		int[][] c = multiply(a,b);
		
		for(int[] arr:c) {
			for(int ele:arr) {
				System.out.print(ele+" ");
			}
			System.out.println();
		}
		
		

	}
	
	public static int[][] multiply(int[][] a,int[][] b){
		int n = a.length;
		
		int[][] c = new int[n][n];
		
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				for(int k=0;k<n;k++) {
					c[i][j] += (a[i][k]*b[k][j]);
				}
			}
		}
		
		return c;
	}

}

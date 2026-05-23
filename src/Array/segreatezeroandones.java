package Array;

public class segreatezeroandones {

	public static void main(String[] args) {
		// Given an array arr consisting of only 0's and 1's 
		int[] arr = {0,0,1,1,0};
		int numzero = 0;
		int numone = 0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==0) numzero++;
			else numone++;
		}
		int st = 0;
		
		while(st<=numzero) {
			arr[st] = 0;
			st++;
		}
		int e = numzero;
		while(e<arr.length) {
			arr[e] = 1;
			e++;
		}
		for(int ele:arr) {
			System.out.print(ele+" ");
		}

	}

}

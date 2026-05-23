package Array;

public class Negativeelement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {20,30,50,-90,30,-7,6,-33,-40};
		int n = arr.length;
		int i = 0;
		while(i<n) {
			if(arr[i]<0) {
				System.out.print(arr[i]+" ");
			}
			i++;
		}
	}

}

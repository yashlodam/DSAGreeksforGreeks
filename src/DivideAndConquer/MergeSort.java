package DivideAndConquer;

public class MergeSort {
	
	public static void printArr(int[] arr) {
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
			
		}
		System.out.println();
	}
	
	
	


	private static void mergeSort(int[] arr, int si, int ei) {
		
		if(si>=ei) {
			return;
		}
		
		int mid = si+(ei-si)/2;
		
		
		
		mergeSort(arr,si,mid); //for left part
		mergeSort(arr,mid+1,ei); //for right part
		
		merge(arr,si,mid,ei);
		
	}


	private static void merge(int[] arr, int si, int mid, int ei) {
		
		int i = si;
		int j = mid+1;
		int k = 0;
		
		int[] temp = new int[ei-si+1];
		
		while(i<=mid && j<=ei) {
			if(arr[i]<arr[j]) {
				temp[k++] = arr[i++];
			}
			else {
				temp[k++] = arr[j++];
			}
		}
		
		//for left 
		
		while(i<=mid) {
			temp[k++] = arr[i++]; 
		}
		
		//for right side 
		
		while(j<=ei) {
			temp[k++] = arr[j++];
		}
		
		
		//copy into existing array
		
		for(k=0,i=si;k<temp.length;k++,i++) {
			arr[i] = temp[k];
		}
		
	}
        public static void main(String[] args) {
		
		int[] arr = {6,3,9,5,2,8};
		mergeSort(arr,0,arr.length-1);
		printArr(arr);
		
 
	   }

}

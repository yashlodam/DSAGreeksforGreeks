package Array;

public class KadansAlgorithmMaxSum {

	public static void main(String[] args) {
		// Kadan's Algo for maxsum if the final sum is negative then take instead of negative zero
		
		int number[] = {-2,-3,4,-1,-2,1,5,-3};
		kadanes(number);

	}

	private static void kadanes(int[] number) {
		int ms = Integer.MIN_VALUE;
		int cs = 0;
		
		for(int i=0;i<number.length;i++) {
			cs = cs+number[i];
			if(cs<0) cs = 0;
			
			ms = Math.max(cs, ms);
		}
		System.out.println("our max Subarray sum is :"+ms);
		
	}

}

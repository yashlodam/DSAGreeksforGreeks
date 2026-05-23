package ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class BasicArrayList {

	public static void main(String[] args) {
		
		ArrayList<Integer> arr = new ArrayList<>();
		arr.add(25);
		arr.add(21);
		arr.add(30);
		arr.add(50);
		
		System.out.println(arr.get(0));
		arr.set(2, 50); //update
		arr.set(3,30); //update
		System.out.println(arr);
		int n = arr.size();
		
		for(int i=0;i<n;i++) {
			System.out.println(arr.get(i)+" ");
		}
		
		for(int ele : arr) {
			System.out.println(ele+" ");
		}
		arr.addFirst(2);
		System.out.println(arr);
		System.out.println(arr.indexOf(50));
		
		// 2,25,50,30
		arr.add(2, 100);
		
		Collections.reverse(arr);
		System.out.println(arr);
	}

}

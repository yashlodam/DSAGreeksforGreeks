package ArrayList;

import java.util.ArrayList;

public class ReverseArrayList {

	public static void main(String[] args) {
		
		ArrayList<Integer> arr = new ArrayList<>();
		arr.add(10);
		arr.add(20);
		arr.add(30);
		arr.add(40);
		arr.add(50);
		
		System.out.println(arr);
		
		int st = 0,end = arr.size()-1;
		
		while(st<=end) {
			int temp = arr.get(st);
			arr.set(st,arr.get(end));
			arr.set(end, temp);
			st++;
			end--;
		}
		System.out.println(arr);
		
		ArrayList<Character> ch = new ArrayList<>();
	
		

	}

}

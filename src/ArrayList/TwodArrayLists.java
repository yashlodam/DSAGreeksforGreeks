package ArrayList;

import java.util.ArrayList;

public class TwodArrayLists {

	public static void main(String[] args) {
		// 2D arrayLists
		
		ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
		
		
		ArrayList<Integer> a = new ArrayList<>();
		a.add(10);
		a.add(20);
		a.add(23);
		ArrayList<Integer> b = new ArrayList<>();
		
		b.add(12);
		b.add(24);
		b.add(36);
		b.add(44);
		b.add(50);
		
		
		
		ArrayList<Integer> c = new ArrayList<>();
		
		c.add(21);
		c.add(26);
		c.add(29);
		c.add(45);
		
		
		
		ArrayList<Integer> d = new ArrayList<>();
		
		d.add(29);
		d.add(17);
		d.add(49);
		d.add(88);


		arr.add(a);
		arr.add(b);
		arr.add(c);
		arr.add(d);
		
//		
//		System.out.println(arr);
		
		for(int i=0;i<arr.size();i++) {
			for(int j=0;j<arr.get(i).size();j++) {
				System.out.print(arr.get(i).get(j)+" ");
			}
			System.out.println();
		}
		
		System.out.println("Using foreach loop =======================================");
		
		for(ArrayList<Integer> list:arr) {
			for(int ele:list) {
				System.out.print(ele+" ");
			}
			System.out.println();
		}

	}

}

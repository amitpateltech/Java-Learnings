package array2D;

import java.util.ArrayList;

public class ArrayList2D {
	public static void main(String []args) {
		ArrayList<Integer> a=new ArrayList<>();
		a.add(23);
		a.add(231);
		a.add(243);
		ArrayList<Integer> b=new ArrayList<>();
		b.add(23);
		b.add(231);
		b.add(243);
		ArrayList<Integer> c=new ArrayList<>();
		c.add(23);
		c.add(231);
		c.add(243);
		ArrayList<ArrayList<Integer>> arr= new ArrayList<>();
		arr.add(a);
		arr.add(b);
		arr.add(c);
		//System.out.println(arr);
//		for(int i=0;i<arr.size();i++) {
//			for(int j=0;j<arr.get(i).size();j++) {
//				System.out.print(arr.get(i).get(j)+" ");
//			}
//			System.out.println();
//		}
		for(ArrayList<Integer> list : arr) {
			for(int ele:list) {
				System.out.print(ele+" ");
			}
			System.out.println();
		}
	}
}

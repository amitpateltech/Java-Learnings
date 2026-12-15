package array2D;

import java.util.ArrayList;

public class Pascletriangle {
	public static void main(String []args) {
		ArrayList<ArrayList<Integer>> arr=new ArrayList<>();
		int n=5;
		for(int i=0;i<n;i++) {
			arr.add(new ArrayList<Integer>());
			for(int j=0;j<=i;j++) {
				if(j==0 || j==i) {
					arr.get(i).add(1);
				}
				else {
					int val=arr.get(i-1).get(j)+arr.get(i-1).get(j-1);
					arr.get(i).add(val);
				}
			}
		}
		for(ArrayList<Integer> list :arr) {
			for(int ele: list) {
				System.out.print(ele+" ");
			}
			System.out.println();
		}
	}
}

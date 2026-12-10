package array;
import java.util.ArrayList;
public class ArrayList1 {
	public static void main(String []args) {
		ArrayList<Integer> ans=new ArrayList<>();
		ans.add(23);
		ans.add(22);
		ans.add(56);
		ans.add(78);
		ans.add(90);
		int n=ans.size();
//		ans.set(0, 200);
//		System.out.println(ans.get(0));
//		System.out.println(ans.get(1));
//		System.out.println(ans.get(2));
		//System.out.println(ans);
		for(int i=0;i<n;i++) {
			//System.out.print(ans.get(i)+" ");
		}
		for(int ele:ans) {
			System.out.print(ele+" ");
		}
	}
}

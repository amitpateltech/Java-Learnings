package array;

public class SmallerThanCurrentElement {
	public static void main(String []args) {
		int arr[]= {8,1,2,2,3};
		int n=arr.length;
		int ans[]=new int [n];
		int a=0;
		for(int i=0;i<n;i++) {
			int count =0;
			for(int j=0;j<n;j++) {
				if(arr[j]<arr[i]) {
					count++;
				}
			}
			ans[a++]=count;
		}
		for(int ele:ans) {
			System.out.print(ele+" ");
		}
	}
}

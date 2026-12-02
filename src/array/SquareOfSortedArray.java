package array;

public class SquareOfSortedArray {
	public static void main(String args[]) {
		int arr[]= {-4,-1,0,3,10};
		int n=arr.length;
		int i=0;
		int j=n-1;
		int k=n-1;
		int res[]=new int [n];
		while(i<=j) {
			if(arr[i]*arr[i]>arr[j]*arr[j]) {
				res[k]=arr[i]*arr[i];
				i++;
			}
			else {
				res[k]=arr[j]*arr[j];
				j--;
			}
			k--;
		}
		for(int ele:res) {
			System.out.print(ele+" ");
		}
	}
}

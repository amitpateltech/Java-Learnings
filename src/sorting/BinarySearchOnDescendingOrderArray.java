package sorting;

public class BinarySearchOnDescendingOrderArray {
	public static void main(String []args) {
		int arr[]= {7,6,5,4,3,2,1};
		int n=arr.length;
		int l=0;
		int h=n-1;
		int t=5;
		boolean found=false;
		while(l<=h) {
			int mid=(l+h)/2;
			if(arr[mid]==t) {
				System.out.print("Found -> idx : "+mid+" Value : "+ arr[mid]);
				found=true;
				break;
			}
			else if(arr[mid]>t) {
				l=mid+1;
			}
			else {
				h=mid-1;
			}
		}
		if(found==false) {
			System.out.print("Not Found");
		}
	}
}

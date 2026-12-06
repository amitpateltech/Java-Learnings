package array;

public class ThirdLargestNumber {
	public static void main(String []args) {
		int arr[]= {3,2,1};
		int max=arr[0];
		int smax=0;
		int tmax=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
		}
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>smax && arr[i]!=max ) {
				smax=arr[i];
			}
		}
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>tmax && arr[i]!=smax && arr[i]<max ) {
				tmax=arr[i];
			}
		}
		System.out.print(tmax);
	}
}

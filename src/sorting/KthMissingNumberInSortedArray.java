package sorting;

public class KthMissingNumberInSortedArray {
	public static void main(String []args) {
		int arr[]= {1,2,3,4};
		int k=2;
		int low=0;
	       int high=arr.length-1;
	       while(low<=high){
	        int mid= low+(high-low)/2;
	        int correct= mid+1;
	        int missing = arr[mid]-correct;
	        if(missing>=k)high=mid-1;
	        else low=mid+1;
	       }
	       System.out.print("Missing Number is : "+(high+1+k));
	}
}

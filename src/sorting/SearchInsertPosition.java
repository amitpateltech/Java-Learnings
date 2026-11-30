package sorting;

public class SearchInsertPosition {
	public static void main(String []args) {
		int nums[]= {1,3,5,6};
		int target =5;
		int n=nums.length;
	       int low=0;
	       int high=n-1;
	       int idx=0;
	       while(low<=high){
	        int mid=low+(high-low)/2;
	        if(nums[mid]<=target){
	            low=mid+1;
	            idx=mid;
	        }
	        else{
	           high=mid-1;
	        }
	       }
	      System.out.print(idx+1);
	}
}

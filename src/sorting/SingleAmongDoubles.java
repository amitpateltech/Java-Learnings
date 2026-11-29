package sorting;

public class SingleAmongDoubles {
	public static void main(String[]args) {
		int nums[]= {1 ,1, 2 ,2 ,3 ,3, 4 ,50 ,50 ,65 ,65};
		int n=nums.length;
		
        if(n==1) {
        	System.out.print(nums[0]);
        	return;
        }
        if(nums[0]!=nums[1]) {
        	System.out.print(nums[0]);
        	return;
        }
        if(nums[n-1]!=nums[n-2]) {
        	System.out.print(nums[n-1]);
        	return;
        }
        int low=0;
        int high=n-1;
        while(low<=high){
         int mid=low+(high-low)/2;
         if(nums[mid]!=nums[mid+1] && nums[mid]!=nums[mid-1]) {
        	 System.out.print(nums[mid]);
         	return;
         }
         int f=mid; int s=mid;
         if(nums[mid-1]==nums[mid]) f=mid-1;
         else s=mid+1;
         int leftelement=f-low;
         int rightelement=high-s;
         if(leftelement%2==0) low=s+1;
         else high=f-1;
        }
	}
}

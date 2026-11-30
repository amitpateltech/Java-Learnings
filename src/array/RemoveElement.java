package array;

public class RemoveElement {
	public static void main(String []args) {
		int nums[]= {3,2,2,3};
		int n=nums.length;
		int i=0;
		int j=n-1;
		int swap=0;
		int val=2;
		 while(i<j){
		        if(nums[i]!=val){
		            i++;
		        }
		        else if(nums[j]==val){
		            j--;
		        }
		        else if(nums[i]==val && nums[j]!=val ){
		            int temp=nums[i];
		            nums[i]=nums[j];
		            nums[j]=temp;
		            i++;
		            j--;
		            swap=i;
		           
		        }
		    }
//		
//		for(int k=0;k<n;k++) {
//			
//			if(nums[k]==val) {
//				break;
//			}
//			swap++;
//			//System.out.print(ele+" ");
//		}
		System.out.print(swap+" ");
	}
}

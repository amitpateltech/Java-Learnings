package basics;

public class Practice_1 {
	public static void main(String []args) {
		int []nums= {0,0,1,1,1,2,2,3,3,4,5};
		int n=nums.length;
		int i=1; 
		int j=2;
		int k=1;
		while(j<n) {
			if(nums[i]<nums[j] &&nums[j]>nums[i-1]) {
				int temp=nums[i];
				nums[i]=nums[j];
				nums[j]=temp;
				i=i+1;
				j=j+1;
				k++;
			}
			else {
				j++;
			}
		}
		System.out.print(k+" ");
		for(int ele:nums) {
			//System.out.print(ele+" ");
		}
	}
}

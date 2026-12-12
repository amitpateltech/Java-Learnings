package array2D;

public class MinimumElementOutOFMaximumElementOfEachRow {
	public static void main(String []args) {
		int arr[][]= {{1,2,3,8},{2,3,4,5},{3,4,5,6,}};
		int finalmax=Integer.MAX_VALUE;
		int idx=0;
		for(int i=0;i<arr.length;i++) {
			int max=0;
			for(int j=0;j<arr[0].length;j++) {
				if(max<arr[i][j]) {
					max=arr[i][j];
				}
			}
	//	System.out.print(max+" ");
			
			if(finalmax>max) {
				finalmax=max;
				idx=i;
			}
		
		}
		System.out.println(idx);
		System.out.println(finalmax);
	}
}

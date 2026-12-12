package array2D;

public class FindRowWithMaximumSum {
	public static void main(String []args) {
		int arr[][]= {{1,2,33,4},{2,7,4,5},{3,4,5,6}};
		
		int maxsum=0;
		int idx=0;
		for(int i=0;i<arr.length;i++) {
			int sum=0;
			for(int j=0;j<arr[0].length;j++) {
				sum=sum+arr[i][j];
			}
			if(sum>maxsum) {
				maxsum=sum;
				idx=i;
			}
		}
		System.out.println(idx);
		System.out.print(maxsum);
	}
}

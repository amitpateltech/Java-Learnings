package array2D;

public class Multiplication {
	public static void main(String []args) {
		int[][] arr = {
			    {1, 2},
			    {3, 4}
			};
		int[][] crr = {
			    {2, 3},
			    {4, 5}
			};
		int [] []brr=new int[arr.length][arr.length];
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				for(int k=0;k<arr.length;k++) {
					brr[i][j]+=arr[i][k]*crr[k][j];
				}
			}
		}
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[0].length;j++) {
				System.out.print(brr[i][j]+" ");
			}
			System.out.println();
		}
	}
}

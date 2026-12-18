package array2D;

public class Multiplication {
	public static void main(String []args) {
		int arr[][]= {{1,2,3,4}};
		int [] []brr=new int[arr.length][arr[0].length];
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[0].length;j++) {
				brr[i][j]=arr[i][j]*arr[j][i]+brr[i][j];
			}
		}
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[0].length;j++) {
				System.out.print(brr[i][j]);
			}
			System.out.println();
		}
	}
}

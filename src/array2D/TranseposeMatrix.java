package array2D;

public class TranseposeMatrix {
	public static void main(String []args) {
		int arr[][]= {{1,2,3,4},{1,2,3,4},{1,2,3,4},{1,2,3,4}};
	for(int i=1;i<arr.length;i++) {
		for (int j=0;j<i;j++) {
			int temp=arr[i][j];
			arr[i][j]=arr[j][i];
			arr[j][i]=temp;
			//System.out.print( " "+arr[i][j]);
			}
			System.out.println();
		}
	for(int i=0;i<arr.length;i++) {
	for (int k=0;k<arr[0].length;k++) {
			System.out.print( " "+arr[i][k]);
		}
		System.out.println();
	}
	}
}

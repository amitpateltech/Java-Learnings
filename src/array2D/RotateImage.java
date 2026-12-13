package array2D;

public class RotateImage {
	public static void main(String[]args) {
		int arr[][]= {{1,2,3},{4,5,6},{7,8,9}};
		
		for(int i=0;i<arr.length;i++) {
			int a=arr.length-1;
			//System.out.println(a);
			for(int j=0;j<arr.length;j++) {
				int temp=arr[i][j];
				arr[i][j]=arr[j+a][i];
				arr[j+a][i]=temp;
				a--;
				System.out.println(j);
			}
		}
		for(int i=0;i<arr.length;i++) {
			for (int k=0;k<arr[0].length;k++) {
					System.out.print( " "+arr[i][k]);
				}
				System.out.println();
			}

	}
}

package array2D;

public class RotateImage {
	public static void main(String[]args) {
		int arr[][]= {{0,1,2},{3,4,5},{6,7,8}};
		
		for(int i=1;i<arr.length;i++) {
			for (int j=0;j<i;j++) {
				int temp=arr[i][j];
				arr[i][j]=arr[j][i];
				arr[j][i]=temp;
				}
			}
		for(int i=0;i<arr.length;i++) {
			int j=arr[0].length-1;
			int a=0;
			
			while(a<j) {
				int temp=arr[i][a];
				arr[i][a]=arr[i][j];
				arr[i][j]=temp;
				a++;
				j--;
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

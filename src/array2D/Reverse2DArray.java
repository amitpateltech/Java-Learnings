package array2D;

public class Reverse2DArray {
	public static void main(String[]args) {
		int arr[][]= {{1,2,3,4},{4,3,2,1},{3,4,5,2}};
		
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
			//System.out.println(a);
		}
		for(int i=0;i<arr.length;i++) {
		for (int k=0;k<arr[0].length;k++) {
				System.out.print( " "+arr[i][k]);
			}
			System.out.println();
		}
	}
}

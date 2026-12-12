package array2D;

import java.util.Scanner;

public class InputOutput {
	public static void main(String []args) {
		//int arr[][]=new int [3][4];
		Scanner sc=new Scanner (System.in);
		int arr[][]= {{1,2,3,4},{4,3,2,1},{3,4,5,2}};
//		for (int i=0;i<arr.length;i++) {
//			for(int j=0;j<arr[0].length;j++) {
//				arr[i][j]=sc.nextInt();
//			}
//		}
//		for (int i=0;i<arr.length;i++) {
//			for(int j=0;j<arr[0].length;j++) {
//				System.out.print( " "+arr[i][j]);
//			}
//			System.out.println();
//		}
		for (int j=0;j<arr[0].length;j++) {
			for(int i=0;i<arr.length;i++) {
				System.out.print( " "+arr[i][j]);
			}
			System.out.println();
		}
		System.out.println(arr[0].length);
		System.out.println(arr.length);
	}
	
}

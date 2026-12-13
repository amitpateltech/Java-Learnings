package array2D;

public class Foreach {
	public static void main(String []args) {
		int arr[][]= {{1,2,3,4},{4,3,2,1},{3,4,5,2}};
		for(int []ele:arr) {
			for(int a: ele) {
				System.out.print(a);
			}
			System.out.println();
		}
	}
}

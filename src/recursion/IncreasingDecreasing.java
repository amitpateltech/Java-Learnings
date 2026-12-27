package recursion;

public class IncreasingDecreasing {
	public static void main(String []args) {
		int a=5;
		print(a);
	}
	public static void print(int num) {
		if(num==0) return ;
		System.out.print(num+" ");
		print(num-1);
		if(num==1) return;
		System.out.print(num+" ");
	}

}

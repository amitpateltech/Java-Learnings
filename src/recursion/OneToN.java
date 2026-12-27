package recursion;

public class OneToN {
	public static void main(String args[]) {
		print(10);
	}
	public static void print(int num) {
		if(num==0)return;
		print(num-1);
		System.out.print(num+" ");
	}
}

package recursion;

public class ReverseOfNumber {
	public static void main(String args[]) {
		int a=789;
		reverse(a,0);
	}
	public static void reverse(int n,int r) {
		if(n==0) {
			System.out.print(r);
			return;
		}
		reverse(n/10,r*10+n%10);
	}

}

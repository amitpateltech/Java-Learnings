package recursion;

public class FactorialOfNumber {
	public static void main(String arga[]) {
		int num=5;
		int f=fact(num);
		System.out.println(f);
		
	}
	public static int fact(int n) {
		if (n==0) return 1;
		int fact=fact(n-1);
		fact=fact*n;
		return fact;
	}

}

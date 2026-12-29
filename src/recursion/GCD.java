package recursion;

public class GCD {
	public static void main(String []args) {
		int a=12;
		int b=16;
		int s=gcd(a,b);
		System.out.print(s);
	}
	public static int gcd(int a, int b) {
	       if(a==0) return b;
	       return gcd(b%a,a);
	    }

}

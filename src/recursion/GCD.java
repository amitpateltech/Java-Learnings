package recursion;

import java.util.Scanner;

public class GCD {
	public static void main(String []args) {
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter the first Number : ");
		int a=sc.nextInt();
		System.out.print("Enter the Second Number : ");
		int b=sc.nextInt();
		int s=gcd(a,b);
		System.out.print(s);
	}
	public static int gcd(int a, int b) {
	       return helper(Math.min(a, b),Math.max(a, b));
	    }
	public static int helper(int a,int b) {
		if(a==0) return b;
		return helper(b%a,a);
	}

}

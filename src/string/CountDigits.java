package string;

import java.util.Scanner;

public class CountDigits {
	public static void main(String []args) {
		Scanner sc=new Scanner(System.in);
//		System.out.print("Enter the number : ");
//		int n=sc.nextInt();
//		String s=Integer.toString(n);
//		System.out.println(s.length());
		System.out.print("Enter the number : ");
		double a=sc.nextDouble();
		String r=Double.toString(a);
		System.out.println(r.length());
	}
}

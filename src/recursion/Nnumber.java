package recursion;

import java.util.Scanner;

public class Nnumber {
	public static void main(String []args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the number : ");
		int a=sc.nextInt();
		print(1,a);
	}
	public static void print(int x,int n) {
		if(x>n) return;
		System.out.print(x+" ");
		print(x+1,n);
	}

}

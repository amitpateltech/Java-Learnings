package recursion;

import java.util.Scanner;

public class AraisedToPowerB {
	public static void main(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter the Number  : ");
		int a=sc.nextInt();
		System.out.print("Enter the Power  : ");
		int b=sc.nextInt();
		System.out.print(pow(a,b));
	}
	public static int pow(int a,int b) {
		if(b==0) return 1;
		int ans=pow(a,b/2);
		if(b%2==0)return ans*ans;
		else return a*ans*ans;
	}

}

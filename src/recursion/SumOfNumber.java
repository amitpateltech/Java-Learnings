package recursion;

public class SumOfNumber {
	public static void main(String args[]) {
		int a=4;
		int res=sum(a);
		System.out.print(res);
	}
public static int sum(int num) {
	if(num==0) return 0;
	return num+sum(num-1);
	}

}